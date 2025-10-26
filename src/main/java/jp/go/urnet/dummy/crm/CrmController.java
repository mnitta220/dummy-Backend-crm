package jp.go.urnet.dummy.crm;

import jp.go.urnet.dummy.common.service.NexusService;
import jp.go.urnet.dummy.common.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * CRMシステムのコントローラークラス
 * /crm/エンドポイントを提供する
 */
@Controller
public class CrmController {

    @Autowired
    private NexusService nexusService;

    /**
     * CRMシステムのメインページを表示する
     * 
     * @param model ビューモデル
     * @return ビューテンプレート名
     */
    @GetMapping("/crm/")
    public String index(Model model) {
        model.addAttribute("title", "dummy-Backend-crm");
        model.addAttribute("systemDate", DateUtil.getSystemDate());
        model.addAttribute("nexusEnv", nexusService.getNexusEnv());
        model.addAttribute("isCrm", nexusService.isCrm());
        model.addAttribute("isMyp", nexusService.isMyp());
        return "index";
    }
}
