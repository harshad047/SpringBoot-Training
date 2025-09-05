package com.tss.sendmail.service;

import org.springframework.stereotype.Service;

import com.tss.sendmail.entity.FileEntity;

@Service
public interface FileService {

	public FileEntity saveFile(String fileName, String contentType, Long fileSize, byte[] fileData);
	
	public FileEntity getFile(Long id);
}