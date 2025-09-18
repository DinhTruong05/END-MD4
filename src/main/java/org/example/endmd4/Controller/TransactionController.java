package org.example.endmd4.Controller;

import jakarta.validation.Valid;
import org.example.endmd4.model.Transaction;
import org.example.endmd4.service.CustomerService;
import org.example.endmd4.service.TransactionService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionService transactionService;


    private final CustomerService customerService;

    public TransactionController(TransactionService transactionService, CustomerService customerService) {
        this.transactionService = transactionService;
        this.customerService = customerService;
    }


    @GetMapping
    public String listTransaction(@RequestParam(required = false) String ten,
                                  @RequestParam(required = false) String loai,
                                  Model model) {
        List<Transaction> list = transactionService.search(ten, loai);
        model.addAttribute("listGD", list);
        return "list-transaction";
    }

    @GetMapping("/add")
    public String formAdd(Model model) {
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("listCustomer", customerService.getAll());
        return "add-transaction";
    }

    @PostMapping("/add")
    public String saveTransaction(
            @ModelAttribute("transaction") @Valid Transaction gd,
            BindingResult result,
            RedirectAttributes redirect,
            Model model) {

        if (result.hasErrors()) {
            // Nếu lỗi, trả lại form kèm dữ liệu khách hàng
            model.addAttribute("listCustomer", customerService.getAll());
            return "add-transaction";
        }

        transactionService.save(gd);
        redirect.addFlashAttribute("message", "Thêm giao dịch thành công!");
        return "redirect:/transaction";
    }

    @GetMapping("/view/{maGd}")
    public String viewTransaction(@PathVariable String maGd, Model model) {
        Transaction gd = transactionService.getById(maGd).orElse(null);
        model.addAttribute("transaction", gd);
        return "view-transaction";
    }

    @GetMapping("/delete/{maGd}")
    public String deleteTransaction(@PathVariable String maGd, RedirectAttributes redirect) {
        transactionService.delete(maGd);
        redirect.addFlashAttribute("message", "Xóa giao dịch thành công!");
        return "redirect:/transaction";
    }
}