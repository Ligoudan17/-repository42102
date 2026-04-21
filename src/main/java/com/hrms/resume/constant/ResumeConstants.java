package com.hrms.resume.constant;

import java.util.Arrays;
import java.util.List;

public final class ResumeConstants {

    private ResumeConstants() {
    }

    public static final String STATUS_PENDING = "待审核";
    public static final String STATUS_APPROVED = "已通过";
    public static final String STATUS_REJECTED = "已拒绝";
    public static final String STATUS_INTERVIEWED = "已面试";

    public static final List<String> ALL_STATUSES = Arrays.asList(
            STATUS_PENDING,
            STATUS_APPROVED,
            STATUS_REJECTED,
            STATUS_INTERVIEWED
    );

    public static final String EDUCATION_HIGH_SCHOOL = "高中";
    public static final String EDUCATION_COLLEGE = "大专";
    public static final String EDUCATION_BACHELOR = "本科";
    public static final String EDUCATION_MASTER = "硕士";
    public static final String EDUCATION_DOCTOR = "博士";

    public static final List<String> ALL_EDUCATIONS = Arrays.asList(
            EDUCATION_HIGH_SCHOOL,
            EDUCATION_COLLEGE,
            EDUCATION_BACHELOR,
            EDUCATION_MASTER,
            EDUCATION_DOCTOR
    );

    public static final String GENDER_MALE = "男";
    public static final String GENDER_FEMALE = "女";

    public static final String EXPERIENCE_GROUP_0_1 = "0-1年";
    public static final String EXPERIENCE_GROUP_1_3 = "1-3年";
    public static final String EXPERIENCE_GROUP_3_5 = "3-5年";
    public static final String EXPERIENCE_GROUP_5_10 = "5-10年";
    public static final String EXPERIENCE_GROUP_10_PLUS = "10年以上";

    public static final List<String> ALL_EXPERIENCE_GROUPS = Arrays.asList(
            EXPERIENCE_GROUP_0_1,
            EXPERIENCE_GROUP_1_3,
            EXPERIENCE_GROUP_3_5,
            EXPERIENCE_GROUP_5_10,
            EXPERIENCE_GROUP_10_PLUS
    );

    public static final int EXPERIENCE_0_1_MAX = 1;
    public static final int EXPERIENCE_1_3_MAX = 3;
    public static final int EXPERIENCE_3_5_MAX = 5;
    public static final int EXPERIENCE_5_10_MAX = 10;

    public static final String DEFAULT_STATUS = STATUS_PENDING;

    public static final int DEFAULT_PAGE_SIZE = 10;

    public static final int DEFAULT_STATISTICS_MONTHS = 6;
}
