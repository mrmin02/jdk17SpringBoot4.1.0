package sys.boot.cms.application.common.system.login.dto.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * @author SEKOREA
 * @version 1.0
 * @see <pre>
 *  Modification Information
 *
 * 	수정일     / 수정자   / 수정내용
 * 	------------------------------------------
 * 	2026-06-16 / 최민석  / 최초 생성
 * </pre>
 * @since 2026-06-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Getter
@Setter
public class LoginRequestDTO {
    /**
     * 로그인
     */
    private String username;
    private String password;
}
