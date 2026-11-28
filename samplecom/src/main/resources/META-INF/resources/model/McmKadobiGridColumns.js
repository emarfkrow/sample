/**
 * MCM_KADOBI grid columns
 */

let McmKadobiGridColumns = [];

$(function() {
    McmKadobiGridColumns = [
        Column.date8('KADO_YMD', Messages['McmKadobiGrid.kadoYmd'], 80, 'primaryKey', null),
        Column.refer('BUSHO_ID', Messages['McmKadobiGrid.bushoId'], 100, 'primaryKey', 'BUSHO_MEI'),
        Column.check('KADOBI_F', Messages['McmKadobiGrid.kadobiF'], 30, ''),
        Column.text('MEMO', Messages['McmKadobiGrid.memo'], 300, '', null),
        Column.cell('UPDATE_TS', Messages['McmKadobiGrid.updateTs'], 230, 'metaInfo optLock', Slick.Formatters.Extends.Timestamp),
    ];
});
