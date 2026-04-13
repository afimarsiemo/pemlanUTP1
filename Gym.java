import java.util.*;

abstract class Member {
    String id, nama;
    int saldo;

    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
        this.saldo = 0;
    }

    abstract int hitungPembayaran(String layanan, int sesi);

    public String getTipe() {
        return this instanceof VIP ? "VIP" : "REGULER";
    }
    
    public int getHarga(String layanan) {
        switch (layanan) {
            case "cardio": 
                return 20000;
            case "yoga":
                return 25000;
            case "personal_training":
                return 40000;
            default:
                return -1;
        }
    }
}

class Reguler extends Member {
    public Reguler(String id, String nama) {
        super(id, nama);
    }

    @Override
    int hitungPembayaran(String layanan, int sesi) {
        int harga = getHarga(layanan);
        int dasar = harga * sesi;

        int diskon = (sesi > 5) ? dasar * 10 / 100 : 0;

        int subtotal = dasar - diskon;
        int pajak = subtotal * 5 / 100;

        return Math.max(0, subtotal + pajak);
    }
}

class VIP extends Member {
    public VIP(String id, String nama) {
        super(id, nama);
    }

    @Override
    int hitungPembayaran(String layanan, int sesi) {
        int harga = getHarga(layanan);
        int dasar = harga * sesi;

        int diskonSesi = (sesi > 5) ? dasar * 10 / 100 : 0;
        int diskonVIP = dasar * 15 / 100;

        int subtotal = dasar - diskonSesi - diskonVIP;
        int pajak = subtotal * 5 / 100;

        return Math.max(0, subtotal + pajak);
    }
}

public class Gym {
    static Map<String, Member> members = new HashMap<>();

    static int getHarga(String layanan) {
        switch (layanan) {
            case "cardio": 
                return 20000;
            case "yoga":
                return 25000;
            case "personal_training":
                return 40000;
            default:
                return -1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {
            String cmd = sc.next();

            if (cmd.equals("ADD")) {
                String tipe = sc.next();
                String id = sc.next();
                String nama = sc.next();

                if (members. containsKey(id)) {
                    System.out.println("Member sudah terdaftar");
                } else {
                    if (tipe.equals("REGULER")) {
                        members.put(id, new Reguler(id, nama));
                    } else {
                        members.put(id, new VIP(id, nama));
                    }
                    System.out.println(tipe + " " + id + "berhasil ditambahkan");    

                }
            }

            else if (cmd.equals("TOPUP")) {
                String id = sc.next();
                int jumlah = sc.nextInt();

                if (!members.containsKey(id)) {
                    System.out.println("Member tidak ditemukan");
                } else {
                    Member m = members.get(id);
                    m.saldo += jumlah;
                    System.out.println("Saldo " + id + ": " + m.saldo);
                }
            }

            else if (cmd.equals("BUY")) {
                String id = sc.next();
                String layanan = sc.next();
                int sesi = sc.nextInt();

                if (!members.containsKey(id)) {
                    System.out.println("Member tidak ditemukan");
                    continue;
                }

                if (getHarga(layanan) == -1) {
                    System.out.println("Layanan tidak valid");
                    continue;
                }

                Member m = members.get(id);
                int total = m.hitungPembayaran(layanan, sesi);

                if (m.saldo < total) {
                    System.out.println("Saldo " + id + " tidak cukup");
                } else {
                    m.saldo -= total;
                    System.out.println("Total bayar " + id + ": " + total);
                    System.out.println("Saldo " + id + ": " + m.saldo);
                }
            }

            else if (cmd.equals("CHECK")) {
                String id = sc.next();

                if (!members.containsKey(id)) {
                    System.out.println("Member tidak ditemukan");
                } else {
                    Member m = members.get(id);
                    System.out.println(m.id + " | " + m.nama + " | " + m.getTipe() + " | saldo: " + m.saldo);
                }
            }

            else if (cmd.equals("COUNT")) {
            }
        }
    }
    
}