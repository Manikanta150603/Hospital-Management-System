package com.hms.services;

import com.hms.entities.Admin;

public interface AdminService {

	Admin getAdminByMailId(String mailId);

}
