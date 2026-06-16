package sys.boot.cms.application.common.system.login.dto.response;

import lombok.*;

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
@Builder
public class LoginResponseDTO {

    private String user_id;
    private String out_yn;
    private String user_seq;
    private String user_status;


}
