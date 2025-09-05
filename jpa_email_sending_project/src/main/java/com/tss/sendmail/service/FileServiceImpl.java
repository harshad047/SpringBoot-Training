package com.tss.sendmail.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tss.sendmail.entity.FileEntity;
import com.tss.sendmail.repositary.FileRepository;

@Service
public class FileServiceImpl implements FileService {
	@Autowired
	private FileRepository<FileEntity> fileRepository;

	@Override
	public FileEntity saveFile(String fileName, String contentType, Long fileSize, byte[] fileData) {
		FileEntity file = new FileEntity();
		file.setFileName(fileName);
		file.setContentType(contentType);
		file.setFileSize(fileSize);
		file.setFileData(fileData);
		return fileRepository.save(file);
	}

	@Override
	public FileEntity getFile(Long id) {
		return fileRepository.findById(id).orElse(null);
	}
}
