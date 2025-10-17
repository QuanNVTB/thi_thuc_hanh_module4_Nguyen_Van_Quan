package vn.codegym.auction.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.codegym.auction.model.Product;
import vn.codegym.auction.repository.CategoryRepository;
import vn.codegym.auction.service.ProductService;

import java.util.*;
@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired private ProductService productService;
    @Autowired private CategoryRepository categoryRepository;


    @GetMapping
    public String list(
            Model model,
            @RequestParam(value="name", required=false) String name,
            @RequestParam(value="minPrice", required=false) Long minPrice,
            @RequestParam(value="cid", required=false) Long cid,
            @RequestParam(value="page", defaultValue="0") int page) {

        int pageSize = 5;
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by("id").ascending());
        Page<Product> productPage = productService.search(name, minPrice, cid, pageable);

        model.addAttribute("productPage", productPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("name", name);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("cid", cid);
        model.addAttribute("categories", categoryRepository.findAll());

        return "products/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepository.findAll());
        return "products/add";
    }

    @PostMapping("/add")
    public String addProduct(@Valid @ModelAttribute("product") Product product,
                             BindingResult br,
                             Model model,
                             RedirectAttributes ra) {
        if (br.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            return "products/add";
        }
        productService.save(product);
        ra.addFlashAttribute("message", " Thêm sản phẩm thành công.");
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Optional<Product> op = productService.findById(id);
        if (op.isEmpty()) {
            ra.addFlashAttribute("error", "Không tìm thấy sản phẩm");
            return "redirect:/products";
        }
        model.addAttribute("product", op.get());
        model.addAttribute("categories", categoryRepository.findAll());
        return "products/edit";
    }

    @PostMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id,
                              @Valid @ModelAttribute("product") Product product,
                              BindingResult br,
                              Model model,
                              RedirectAttributes ra) {
        if (br.hasErrors()) {
            model.addAttribute("categories", categoryRepository.findAll());
            return "products/edit";
        }
        product.setId(id);
        productService.save(product);
        ra.addFlashAttribute("message", "✅ Cập nhật sản phẩm thành công.");
        return "redirect:/products";
    }

    @PostMapping("/delete")
    public String deleteSelected(@RequestParam(value="ids", required=false) List<Long> ids,
                                 RedirectAttributes ra) {
        if (ids != null && !ids.isEmpty()) {
            productService.deleteAllByIds(ids);
            ra.addFlashAttribute("message", "Đã xóa " + ids.size() + " sản phẩm.");
        } else {
            ra.addFlashAttribute("error", "Chưa có sản phẩm được chọn.");
        }
        return "redirect:/products";
    }
}
