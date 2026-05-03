package ma.formations.rest.service.user;

import ma.formations.rest.dtos.user.PermissionVo;
import ma.formations.rest.dtos.user.RoleVo;
import ma.formations.rest.dtos.user.UserVo;

public interface IUserService {
    void save(UserVo user);

    void save(RoleVo role);

    void save(PermissionVo vo);

    RoleVo getRoleByName(String role);

    PermissionVo getPermissionByName(String authority);
}
