package com.example.demo;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

/**
 * packageName    : com.example.demo
 * fileName       : UserDocumentRepository
 * author         : choisujin
 * date           : 2025. 9. 21.
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025. 9. 21.        choisujin       최초 생성
 */
public interface UserDocumentRepository extends ElasticsearchRepository<UserDocument, String> {

}
