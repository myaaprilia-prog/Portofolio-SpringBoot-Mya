package com.portofolio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.portofolio.model.ContactMessage;
import com.portofolio.model.Profile;
import com.portofolio.model.Project;
import com.portofolio.model.Skill;
import com.portofolio.repository.ContactMessageRepository;
import com.portofolio.repository.ProjectRepository;
import com.portofolio.repository.SkillRepository;

import jakarta.annotation.PostConstruct;

@Service
public class PortofolioService {
    private final Profile profile = new Profile(
        "Mya Aprilia Melani Putri",
        "202515039",
        "Teknologi Rekayasa Perangkat Lunak",
        "Politeknik Kelapa Sawit Citra Widya Edukasi",
        "/images/profile.svg",
        "Saya adalah mahasiswa Teknologi Rekayasa Perangkat Lunak yang tertarik pada pengembangan aplikasi, desain antarmuka, dan pemanfaatan teknologi untuk menyelesaikan masalah.",
        "myaaprilia685@gmail.com",
        "https://github.com/myaaprilia-prog"
    );

    private final SkillRepository skillRepository;
    private final ProjectRepository projectRepository;
    private final ContactMessageRepository contactMessageRepository;

    public PortofolioService(SkillRepository skillRepository,
                             ProjectRepository projectRepository,
                             ContactMessageRepository contactMessageRepository) {
        this.skillRepository = skillRepository;
        this.projectRepository = projectRepository;
        this.contactMessageRepository = contactMessageRepository;
    }

    @PostConstruct
    public void initData() {
        if (skillRepository.count() == 0) {
            skillRepository.saveAll(List.of(
                new Skill("Java", "Dasar"),
                new Skill("Cisco", "Dasar"),
                new Skill("MySQL", "Dasar"),
                new Skill("Spring Boot", "Dasar"),
                new Skill("UI/UX Design", "Menengah"),
                new Skill("Figma", "Menengah"),
                new Skill("Manajemen Waktu", "Bakat"),
                new Skill("Dasar Akuntansi & Pencatatan Keuangan", "Bakat"),
                new Skill("Kerja Sama Tim", "Bakat"),
                new Skill("Kemauan Belajar & Beradaptasi", "Bakat")
            ));
        }

        if (projectRepository.count() == 0) {
            projectRepository.saveAll(List.of(
                new Project("SawiTara",
                    "Perancangan antarmuka (UI/UX) aplikasi untuk membantu pengelolaan persediaan barang operasional perkebunan kelapa sawit agar pencatatan stok masuk, keluar, dan pemantauan barang lebih rapi dan mudah digunakan.",
                    "Figma, UI/UX Design"),
                new Project("ROOMIE",
                    "Aplikasi web pemesanan ruangan dan lapangan kampus yang memudahkan mahasiswa maupun staf dalam melihat jadwal ketersediaan, mengajukan reservasi fasilitas, dan mengelola status peminjaman secara terstruktur.",
                    "Next.js, Prisma, MySQL"),
                new Project("Data Inventory Minimarket",
                    "Aplikasi berbasis Java untuk mengelola data barang minimarket menggunakan konsep pemrograman berorientasi objek (OOP) dan ArrayList, mencakup pencatatan produk, stok, serta pembaruan data barang.",
                    "Java, OOP, ArrayList"),
                new Project("Web Portofolio Pribadi",
                    "Aplikasi portofolio web pribadi berbasis Spring Boot dengan tampilan HTML Thymeleaf, desain modern responsif, serta endpoint REST API JSON yang telah diuji menggunakan HTTPie.",
                    "Java, Spring Boot, Thymeleaf, REST API"),
                new Project("Sistem Laundry",
                    "Aplikasi tugas kelompok berbasis Java yang mengimplementasikan operasi CRUD (Create, Read, Update, Delete) untuk mengelola data pelanggan, jenis layanan cucian, status pengerjaan, dan transaksi laundry.",
                    "Java, CRUD, OOP")
            ));
        }
    }

    public Profile getProfile() { return profile; }

    public List<Skill> getSkills() { return skillRepository.findAll(); }

    public List<Project> getProjects() { return projectRepository.findAll(); }

    public Optional<Project> findProject(Long id) {
        return projectRepository.findById(id);
    }

    public Project addProject(Project project) {
        project.setId(null);
        return projectRepository.save(project);
    }

    public Optional<Project> updateProject(Long id, Project updated) {
        return projectRepository.findById(id).map(existing -> {
            existing.setJudul(updated.getJudul());
            existing.setDeskripsi(updated.getDeskripsi());
            existing.setTeknologi(updated.getTeknologi());
            return projectRepository.save(existing);
        });
    }

    public boolean deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            return false;
        }
        projectRepository.deleteById(id);
        return true;
    }

    public ContactMessage addMessage(ContactMessage message) {
        message.setId(null);
        return contactMessageRepository.save(message);
    }

    public List<ContactMessage> getMessages() {
        return contactMessageRepository.findAll();
    }
}
