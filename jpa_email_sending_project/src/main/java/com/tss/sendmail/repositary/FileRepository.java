package com.tss.sendmail.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tss.sendmail.entity.FileEntity;

public interface FileRepository<File> extends JpaRepository<FileEntity, Long> {
}