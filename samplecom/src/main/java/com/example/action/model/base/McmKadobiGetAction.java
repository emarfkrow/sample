package com.example.action.model.base;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import com.example.entity.McmKadobi;

import jp.co.golorp.emarf.action.BaseAction;
import jp.co.golorp.emarf.exception.NoDataError;

/**
 * MCM_KADOBI照会
 *
 * @author emarfkrow
 */
public class McmKadobiGetAction extends BaseAction {

    /** MCM_KADOBI照会処理 */
    @Override
    public Map<String, Object> running(final LocalDateTime at, final String by, final Map<String, Object> form) {

        Map<String, Object> map = new HashMap<String, Object>();

        // 主キーのチェック
        boolean isAllKey = true;

        Object kadoYmd = form.get("kadoYmd");
        if (kadoYmd == null) {
            kadoYmd = form.get("McmKadobi.kadoYmd");
        }
        if (kadoYmd == null) {
            isAllKey = false;
        }

        Object bushoId = form.get("bushoId");
        if (bushoId == null) {
            bushoId = form.get("McmKadobi.bushoId");
        }
        if (bushoId == null) {
            isAllKey = false;
        }

        // 主キーが不足していたら終了
        if (!isAllKey) {
            return map;
        }

        try {
            McmKadobi mcmKadobi = McmKadobi.get(kadoYmd, bushoId);
            map.put("McmKadobi", mcmKadobi);
        } catch (NoDataError e) {
            if (form.get("IsSilent") == null || !form.get("IsSilent").equals("true")) {
                throw e;
            }
        }

        return map;
    }

}
