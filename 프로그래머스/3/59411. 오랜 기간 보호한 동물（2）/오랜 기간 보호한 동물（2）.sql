SELECT a.ANIMAL_ID, a.NAME
FROM ANIMAL_INS AS a INNER JOIN (SELECT a.ANIMAL_ID, DATEDIFF(b.DATETIME, a.DATETIME) + 1 AS sub
                                FROM ANIMAL_INS AS a INNER JOIN ANIMAL_OUTS AS b
                                ON a.ANIMAL_ID = b.ANIMAL_ID
                                ORDER BY sub DESC
                                LIMIT 2) AS b
ON a.ANIMAL_ID = b.ANIMAL_ID