package com.campus.share.service.impl;

import com.campus.share.dao.DonateDao;
import com.campus.share.entity.Donate;
import com.campus.share.service.DonateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DonateServiceImpl implements DonateService {

    @Autowired
    private DonateDao donateDao;

    @Override
    public boolean addDonate(Donate donate) {
        return donateDao.insert(donate) > 0;
    }
}