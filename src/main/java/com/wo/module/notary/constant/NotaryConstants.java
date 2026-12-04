package com.wo.module.notary.constant;

public abstract class NotaryConstants {
	public final static String NAVIGATE_EDIT = "notaryEdit.faces";
	public final static String NAVIGATE_SEARCH = "notary.faces";
	
	public final static String TEMPLATE_FILE_PATH = "com/wo/template/templateNotary.xlsx";
	
	public final static String TEMPLATE_FILE_NAME = "Notary";
	public final static String TEMPLATE_FILE_NAME_ERROR = "ErrorNotary";
	public final static String TEMPLATE_FILE_NAME_SHEET_NOTARY = "Notary";
	public final static String TEMPLATE_FILE_NAME_SHEET_CATEGORY = "ListKategori";
	
	public final static String SEARCH_BY_AREA = "SEARCH_BY_AREA";
	public final static String SEARCH_BY_NOTARY_NAME = "SEARCH_BY_NOTARY_NAME";
	public final static String SEARCH_BY_AREA_CODE = "SEARCH_BY_AREA_CODE";
	public final static String SEARCH_BY_CATEGORY = "SEARCH_BY_CATEGORY";
	
	public final static String SIGN_MINUS = "-";
	public final static String SIGN_PLUS = "+";
	
	public final static int EXCEL_ROW_IDX_GRID_START_DATA = 1;
	
	public final static int EXCEL_ROW_IDX_LIST_GRADE_GRID_HEADER = 0;
	public final static int EXCEL_ROW_IDX_LIST_GRADE_GRID_START_DATA = 1;
	
	public final static int EXCEL_COL_IDX_COMPANY_NAME = 0;
	public final static int EXCEL_COL_IDX_PLAN_TYPE = 1;
	
	public final static int EXCEL_ROW_IDX_LIST_CATEGORY_GRID_START_DATA = 1;
	
	public final static int EXCEL_COL_IDX_LIST_CATEGORY_CATEGORY_NAME = 0;
	
	public final static String EMPTY = "";
	
	public final static String STATUS_WAITING_APPROVAL_CDU_CHECKER = "waiting approval CDU Checker";
	public final static String STATUS_WAITING_APPROVAL_LEGAL = "waiting approval Legal";
	public final static String STATUS_WAITING_APPROVAL_SPV_LEGAL = "waiting approval SPV Legal";
	public final static String STATUS_COMPLETE = "complete";
	public final static String STATUS_REJECTED = "rejected";
	public final static String STATUS_REVISION = "revision";
	public final static String STATUS_FILTER_ALL = "All";
	public final static String STATUS_FILTER_REJECTED = "Rejected";
	public final static String STATUS_FILTER_WAITING_APPROVAL = "Waiting Approval";
	public final static String RESPONSIBILITY_CDU_CHECKER = "Role CDU Checker";
	public final static String RESPONSIBILITY_CDU_MAKER = "Role CDU Maker";
	public final static String RESPONSIBILITY_LEGAL = "Legal";
	public final static String RESPONSIBILITY_SPV_LEGAL = "SPV Legal";
	public final static String NAVIGATE_TASK = "notaryTask.faces";
	public final static String NAVIGATE_TASK_EDIT = "notaryTaskEdit.faces";
	public final static String NAVIGATE_HISTORY = "notaryHistory.faces";
	public final static String SEARCH_BY_STATUS = "SEARCH_BY_STATUS";
	public final static String SEARCH_BY_DAFTAR_NOTARIS = "SEARCH_BY_DAFTAR_NOTARIS";
	public final static String SEARCH_BY_PICKER_NOTARIS = "SEARCH_BY_PICKER_NOTARIS";
	public final static String SEARCH_BY_WAITING_APPROVAL = "SEARCH_BY_WAITING_APPROVAL";
	public final static String SEARCH_BY_USER_PENGAJU = "SEARCH_BY_USER_PENGAJU";
	public final static String SEARCH_BY_MAKER_TASK = "SEARCH_BY_MAKER_TASK";
	public final static String SEARCH_BY_INBOX_OR_REJECTED = "SEARCH_BY_INBOX_OR_REJECTED";
	public final static String SEARCH_BY_LEGAL_TASK = "SEARCH_BY_LEGAL_TASK";
	public final static String SEARCH_BY_JENIS_PENGAJUAN = "SEARCH_BY_JENIS_PENGAJUAN";
	public final static String REVISI_TARGET_MAKER = "MAKER";
	public final static String REVISI_TARGET_LEGAL = "LEGAL";
	public final static String HISTORY_REVISION_SPV_TO_LEGAL = "Revision by SPV Legal to Legal";
	public final static String HISTORY_APPROVE_SPV_LEGAL = "Approve by SPV Legal";
	public final static String PREFIX_NO_PENGAJUAN_BARU = "NB";
	public final static String PREFIX_NO_PENGAJUAN_PERPANJANGAN = "NP";
	public final static String PREFIX_NO_PENGAJUAN_UPDATE_DOKUMEN = "NU";
	public final static String PREFIX_NO_PENGAJUAN_CATATAN_KHUSUS = "NK";
	public final static String PREFIX_NO_PENGAJUAN_CATATAN_KHUSUS_FREEZE = "NF";
	public final static String PREFIX_NO_PENGAJUAN_CATATAN_KHUSUS_DELISTING = "D";
	public final static String JENIS_PENGAJUAN_NOTARIS_BARU = "Notaris Baru";
	public final static String JENIS_PENGAJUAN_PERPANJANGAN = "Perpanjangan";
	public final static String JENIS_PENGAJUAN_UPDATE_DOKUMEN = "Update Dokumen";
	public final static String JENIS_PENGAJUAN_CATATAN_KHUSUS = "Catatan Khusus";
	public final static String JENIS_PENGAJUAN_CATATAN_KHUSUS_ACTIVE = "Catatan Khusus - Active";
	public final static String JENIS_PENGAJUAN_CATATAN_KHUSUS_FREEZE = "Catatan Khusus - Freeze";
	public final static String JENIS_PENGAJUAN_CATATAN_KHUSUS_DELISTING = "Catatan Khusus - Delisting";

	public static String normalizeResponsibility(String name) {
		String value = name == null ? "" : name.trim();
		if (value.length() >= 5 && value.regionMatches(true, 0, "Role ", 0, 5)) {
			value = value.substring(5).trim();
		}
		return value;
	}

	public static boolean isResponsibility(String expected, String actual) {
		return normalizeResponsibility(expected).equalsIgnoreCase(normalizeResponsibility(actual));
	}

	public static boolean isCatatanKhususJenis(String jenisPengajuan) {
		if (jenisPengajuan == null) {
			return false;
		}
		return JENIS_PENGAJUAN_CATATAN_KHUSUS.equals(jenisPengajuan)
				|| jenisPengajuan.startsWith(JENIS_PENGAJUAN_CATATAN_KHUSUS + " -");
	}

	public static String jenisCatatanKhusus(String listingStatus) {
		if (LISTING_STATUS_FREEZE.equals(listingStatus)) {
			return JENIS_PENGAJUAN_CATATAN_KHUSUS_FREEZE;
		}
		if (LISTING_STATUS_DELISTING.equals(listingStatus)) {
			return JENIS_PENGAJUAN_CATATAN_KHUSUS_DELISTING;
		}
		return JENIS_PENGAJUAN_CATATAN_KHUSUS_ACTIVE;
	}
	public final static String LISTING_STATUS_ACTIVE = "Active";
	public final static String LISTING_STATUS_FREEZE = "Freeze";
	public final static String LISTING_STATUS_DELISTING = "Delisting";
	public final static String CATATAN_ROLE_LEGAL = "LEGAL";
	public final static String CATATAN_ROLE_MAKER = "MAKER";
	public final static String NAVIGATE_CATATAN_KHUSUS = "notaryCatatanKhusus.faces";
	public final static int CATATAN_KHUSUS_MAX_FILE_BYTES = 2097152;
	public final static String SESSION_JENIS_PENGAJUAN = "notaryJenisPengajuan";
	public final static String SESSION_FROM_TASK = "notaryFromTask";

	public final static String[] NOTARY_PERPANJANGAN_DOCUMENT_TYPES = {
			"Perjanjian Kerjasama (PKS)",
			"Lampiran 1-Surat Pernyataan",
			"Formulir Penilaian Notaris",
			"Formulir AP Assessment",
			"Formulir Third Party Assessment Checklist (aspek PDP)",
			"Hasil SLIK 1 (satu) bulan terakhir sebelum tanggal pengajuan dengan hasil kolektibilitas lancar"
	};

	public final static int[] NOTARY_PERPANJANGAN_DOCUMENT_NOS = { 1, 2, 4, 5, 6, 7 };

	public final static String[] NOTARY_DOCUMENT_TYPES = {
			"Surat Permohonan Rekanan Notaris",
			"SK Pengangkatan Notaris",
			"Berita acara sumpah jabatan Notaris",
			"SK Pengangkatan PPAT",
			"Berita acara sumpah jabatan PPAT",
			"Bukti Kerjasama dengan Bank",
			"Surat Pernyataan pernyataan tidak sedang tersangkut pelanggaran kode etik Notaris/PPAT (draft MBI)",
			"Curriculum Vitae (CV)",
			"Bukti kepemilikan kantor",
			"Foto Kantor (tampak depan, dalam dan filling cabinet)",
			"Lampiran tarif biaya Notaris",
			"Surat keterangan dari ikatan Notaris dan PPAT memiliki rekam jejak yang baik",
			"GoAML",
			"Form AP Assessment Notaris/PPAT",
			"Bukti kepemilikan rekening di Maybank Indonesia",
			"Hasil screening melalui sistem SironKYC Tidak terdapat catatan negative atau lolos screening melalui system Pandawa",
			"SLIK 1 bulan terakhir sebelum pengajuan dengan hasil kolektibilitas lancar",
			"Formulir Third Party Assessment Checklist (aspek PDP) yang lengkap diisi secara benar dan telah ditandatangani notaris",
			"Lampiran Kesepakatan Kerjasama Ketentuan Pelindungan Data Pribadi (PDP) antara Pengendali Data Pribadi dengan Prosesor Data Pribadi"
	};
	
}
