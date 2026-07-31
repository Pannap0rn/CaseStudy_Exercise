# CaseStudy_Exercise
กรณีศึกษาที่ 6: ระบบสร้างคู่เพื่อนร่วมกิจกรรม
1. ข้อมูลนำเข้าและผลลัพธ์ที่ต้องการ
    ข้อมูลนำเข้า (Input): รายชื่อนักศึกษาจำนวน n คน (เช่น รายชื่อในรูปแบบ Array หรือ List ของ String)
    ผลลัพธ์ที่ต้องการ (Output): รายชื่อคู่ทั้งหมดที่ไม่ซ้ำกัน โดยคนที่อยู่ก่อนจะจับคู่กับทุกคนที่อยู่ถัดไป

2. ความหมายของขนาดข้อมูล (n)
    n คือ จำนวนนักศึกษาทั้งหมดที่เข้าร่วมกิจกรรม

3. แนวคิดหรือ Pseudocodeใช้ Nested Loop (ลูปซ้อนลูป) โดย:
    Outer Loop (i): วนตั้งแต่คนแรก (0) ถึงคนก่อนสุดท้าย (n-2)
    Inner Loop (j): วนตั้งแต่คนถัดไป (i+1) ถึงคนสุดท้าย (n-1)
   
    Pseudocode
- ALGORITHM PairStudents(students, n)
    FOR i = 0 TO n - 2 DO
        FOR j = i + 1 TO n - 1 DO
            PRINT students[i] + "-" + students[j]
        END FOR
    END FOR
END ALGORITHM

4. โปรแกรมภาษา Java
    อยู่ในไฟล์ Group6Exercise

5. คำสั่งหลัก หรือ Basic Operation ที่ใช้วิเคราะห์
    Basic Operation: การเปรียบเทียบ/การจับคู่ในลูปข้างในสุด หรือคำสั่ง PRINT / pairs.add()

6. วิเคราะห์จำนวนครั้งที่คำสั่งหลักทำงานจำนวนคู่ทั้งหมด $C(n)$ คำนวณได้จากการรวมรอบของ Inner Loop:
    $$C(n) = (n-1) + (n-2) + (n-3) + \dots + 1 = \frac{n(n-1)}{2} = \frac{n^2 - n}{2}$$
   
7. วิเคราะห์กรณี Best Case, Worst Case และ Average Case
เนื่องจากไม่ว่าข้อมูลจะมาในรูปแบบใด โปรแกรมต้องวนลูปจับคู่ให้ครบทุกคู่อยู่ดี:
    Best Case: $\frac{n(n-1)}{2}$ ครั้ง
    Worst Case: $\frac{n(n-1)}{2}$ ครั้ง
    Average Case: $\frac{n(n-1)}{2}$ ครั้ง

8. Time Complexityเนื่องจากจำนวนการทำงานเท่ากันทุกกรณี ($C(n) = \frac{n^2 - n}{2}$):
    Big O (O): O(n^2)
    Big Omega ($\Omega$): $\Omega(n^2)$
    Big Theta ($\Theta$): $\Theta(n^2)$

9. วิเคราะห์ Auxiliary Space Complexity (ตามเงื่อนไขโจทย์)
    กรณีแสดงผลทันที (Print Directly):O(1) — ไม่มีการสร้างโครงสร้างข้อมูลเพิ่มเติมเพื่อเก็บคู่ ผลลัพธ์ถูกพ่นออกหน้าจอทันที
    กรณีเก็บคู่ทั้งหมดไว้ใน ArrayList:O(n^2) — เนื่องจากต้องใช้พื้นที่ใน ArrayList สำหรับเก็บคู่ทั้งหมดจำนวน $\frac{n(n-1)}{2}$ คู่

10. แนวทางปรับปรุงอัลกอริทึมให้มีประสิทธิภาพมากขึ้น
    1. ด้าน Time Complexity:ทางทฤษฎีการสร้างทุกคู่ที่เป็นไปได้ (n choose 2) จะต้องใช้เวลาขั้นต่ำ O(n^2) เสมอ ไม่สามารถลด Time Complexity ให้ต่ำกว่า O(n^2) ได้
    2. ด้าน Space & System Performance:
       หากต้องนำผลลัพธ์ไปใช้งานต่อโดยไม่อยากเปลืองหน่วยความจำ O(n^2) ควรใช้ Iterator / Generator Pattern เพื่อดึงคู่ถัดไปมาใช้ทีละคู่แบบ Lazy Evaluation แทนการสร้าง ArrayList ก้อนใหญ่
       หากต้องการพิมพ์ลง Console จำนวนมากๆ ควรใช้ BufferedWriter แทน System.out.println เพื่อลด I/O Overhead
