package sys.boot.cms.application.common.system.jwt.vo;

import lombok.Data;

@Data
public class JwtVO {

    private String access_token;
    private String refresh_token;

}
