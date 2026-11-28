package com.example.form.model.base;

import java.util.List;
import java.util.Map;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;

import jakarta.validation.Valid;
import jp.co.golorp.emarf.process.BaseProcess;
import jp.co.golorp.emarf.validation.IForm;

/**
 * 稼働日マスタ一覧登録フォーム
 *
 * @author emarfkrow
 */
public class McmKadobiSRegistForm implements IForm {

    // /** logger */
    // private static final Logger LOG = LoggerFactory.getLogger(McmKadobiRegistForm.class);

    /** 稼働日マスタ登録フォームのリスト */
    @Valid
    private List<McmKadobiRegistForm> mcmKadobiGrid;

    /**
     * @return 稼働日マスタ登録フォームのリスト
     */
    public List<McmKadobiRegistForm> getMcmKadobiGrid() {
        return mcmKadobiGrid;
    }

    /**
     * @param p 稼働日マスタ登録フォームのリスト
     */
    public void setMcmKadobiGrid(final List<McmKadobiRegistForm> p) {
        this.mcmKadobiGrid = p;
    }

    /** 関連チェック */
    @Override
    public void validate(final Map<String, String> errors, final BaseProcess baseProcess) {
        if (this.mcmKadobiGrid != null) {
            for (int i = 0; i < this.mcmKadobiGrid.size(); i++) {
                McmKadobiRegistForm form = this.mcmKadobiGrid.get(i);
                if (form != null) {
                    Map<String, String> gridErrors = new java.util.LinkedHashMap<String, String>();
                    form.validate(gridErrors, baseProcess);
                    BaseProcess.copyGridErrors(errors, "McmKadobiGrid", i, gridErrors);
                }
            }
        }
    }

}
