package com.devsuperior.dsmeta.repositories;

import com.devsuperior.dsmeta.projections.ReportProjection;
import com.devsuperior.dsmeta.projections.SumaryProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.devsuperior.dsmeta.entities.Sale;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    @Query(value = """
            SELECT
                TB_SALES.ID AS id,
                TB_SALES.DATE AS date,
                TB_SALES.AMOUNT AS amount,
                TB_SELLER.NAME AS name
            FROM TB_SALES
            INNER JOIN TB_SELLER
                ON TB_SALES.SELLER_ID = TB_SELLER.ID
            WHERE TB_SALES.DATE BETWEEN :data_inicial AND :data_final
            AND UPPER(TB_SELLER.NAME) LIKE UPPER(CONCAT('%', :name, '%'))
            """,
            countQuery = """
            SELECT COUNT(*)
            FROM TB_SALES
            INNER JOIN TB_SELLER
                ON TB_SALES.SELLER_ID = TB_SELLER.ID
            WHERE TB_SALES.DATE BETWEEN :data_inicial AND :data_final
            AND UPPER(TB_SELLER.NAME) LIKE UPPER(CONCAT('%', :name, '%'))
            """,
            nativeQuery = true)
    Page<ReportProjection> searchSaleByName(
            @Param("data_inicial") LocalDate dataInicial,
            @Param("data_final") LocalDate dataFinal,
            @Param("name") String name,
            Pageable pageable
    );

    @Query(value = "select " +
            "        TB_SELLER.Name as name, " +
            "         sum(Amount) as soma " +
            " from TB_SALES  " +
            " inner join TB_SELLER " +
            " on TB_SALES.SELLER_ID = TB_SELLER.id " +
            " where DATE between :data_inicial and :data_final  " +
            " GROUP BY TB_SELLER.ID, TB_SELLER.NAME ",
    nativeQuery = true)
    List<SumaryProjection> searchSaleByDate(
            @Param("data_inicial") LocalDate dataInicial,
            @Param("data_final") LocalDate dataFinal
    );
}