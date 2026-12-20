package com.sakhi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sakhi.entity.NGO;
import com.sakhi.repository.NGORepository;
import com.sakhi.service.NGOService;
import com.sakhi.exception.ResourceNotFoundException;

@Service
public class NGOServiceImpl implements NGOService {

    private final NGORepository ngoRepository;

    public NGOServiceImpl(NGORepository ngoRepository) {
        this.ngoRepository = ngoRepository;
    }

    // 1. Register NGO
    @Override
    @Transactional
    public NGO registerNGO(NGO ngo) {

        if (ngoRepository.existsByEmail(ngo.getEmail())) {
            throw new IllegalArgumentException(
                    "An NGO with this email already exists.");
        }

        ngo.setApproved(false);

        return ngoRepository.save(ngo);
    }

    // 2. Get only approved NGOs
    @Override
    @Transactional(readOnly = true)
    public List<NGO> getApprovedNGOs() {

        return ngoRepository.findByApprovedTrue();
    }

    // 3. Get NGOs waiting for admin approval
    @Override
    @Transactional(readOnly = true)
    public List<NGO> getPendingNGOs() {

        return ngoRepository.findByApprovedFalse();
    }

    // 4. Get NGO by ID
    @Override
    @Transactional(readOnly = true)
    public NGO getNGOById(Long id) {

        return ngoRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException("NGO not found"));
    }

    // 5. Approve NGO
    @Override
    @Transactional
    public void approveNGO(Long id) {

        NGO ngo = getNGOById(id);

        ngo.setApproved(true);

        ngoRepository.save(ngo);
    }

    // 6. Reject NGO
    @Override
    @Transactional
    public void rejectNGO(Long id) {

        NGO ngo = getNGOById(id);

        ngoRepository.delete(ngo);
    }
}