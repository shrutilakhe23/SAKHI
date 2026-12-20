package com.sakhi.service;

import java.util.List;

import com.sakhi.entity.NGO;

public interface NGOService {

    NGO registerNGO(NGO ngo);

    List<NGO> getApprovedNGOs();

    List<NGO> getPendingNGOs();

    NGO getNGOById(Long id);

    void approveNGO(Long id);

    void rejectNGO(Long id);
}
