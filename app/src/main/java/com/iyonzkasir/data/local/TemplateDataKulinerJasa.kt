package com.iyonzkasir.data.local

internal val TEMPLATE_RAW_RESTO = """
Nasi & Ayam | Nasi Ayam Goreng | 18000 | 11000 | porsi
Nasi & Ayam | Nasi Ayam Bakar | 20000 | 12500 | porsi
Nasi & Ayam | Nasi Ayam Geprek | 16000 | 9500 | porsi
Nasi & Ayam | Nasi Ayam Crispy | 17000 | 10000 | porsi
Nasi & Ayam | Nasi Ayam Lalapan | 19000 | 11500 | porsi
Nasi & Ayam | Nasi Bebek Goreng | 28000 | 18000 | porsi
Nasi & Ayam | Nasi Bebek Bakar | 30000 | 19500 | porsi
Nasi & Ayam | Nasi Campur Bali | 22000 | 13500 | porsi
Nasi & Ayam | Nasi Padang Rendang | 25000 | 15500 | porsi
Nasi & Ayam | Nasi Padang Ayam Pop | 23000 | 14000 | porsi
Nasi & Ayam | Nasi Kuning Komplit | 20000 | 12000 | porsi
Nasi & Ayam | Nasi Uduk Ayam | 19000 | 11500 | porsi
Mie & Nasi Goreng | Nasi Goreng Spesial | 20000 | 11500 | porsi
Mie & Nasi Goreng | Nasi Goreng Seafood | 25000 | 15500 | porsi
Mie & Nasi Goreng | Nasi Goreng Ayam | 18000 | 10000 | porsi
Mie & Nasi Goreng | Nasi Goreng Kampung | 17000 | 9000 | porsi
Mie & Nasi Goreng | Mie Goreng Spesial | 19000 | 10500 | porsi
Mie & Nasi Goreng | Mie Goreng Seafood | 24000 | 14500 | porsi
Mie & Nasi Goreng | Mie Kuah Ayam | 18000 | 10000 | porsi
Mie & Nasi Goreng | Kwetiau Goreng | 21000 | 12000 | porsi
Mie & Nasi Goreng | Bihun Goreng | 18000 | 9500 | porsi
Mie & Nasi Goreng | Capcay Goreng | 20000 | 11000 | porsi
Seafood & Ikan | Ikan Bakar Rica | 35000 | 22000 | porsi
Seafood & Ikan | Ikan Goreng Lalapan | 30000 | 18500 | porsi
Seafood & Ikan | Udang Saus Padang | 38000 | 24000 | porsi
Seafood & Ikan | Udang Goreng Tepung | 35000 | 21500 | porsi
Seafood & Ikan | Cumi Saus Tiram | 35000 | 22000 | porsi
Seafood & Ikan | Cumi Goreng Tepung | 33000 | 20000 | porsi
Seafood & Ikan | Kepiting Saus Padang | 65000 | 43000 | porsi
Seafood & Ikan | Kerang Saus Padang | 30000 | 18000 | porsi
Seafood & Ikan | Lele Goreng Lalapan | 17000 | 10000 | porsi
Seafood & Ikan | Nila Bakar | 28000 | 17000 | porsi
Daging & Sate | Sate Ayam 10 Tusuk | 22000 | 13000 | porsi
Daging & Sate | Sate Kambing 10 Tusuk | 38000 | 25000 | porsi
Daging & Sate | Sate Sapi 10 Tusuk | 35000 | 22500 | porsi
Daging & Sate | Rendang Sapi | 28000 | 17500 | porsi
Daging & Sate | Iga Bakar Madu | 45000 | 29000 | porsi
Daging & Sate | Sop Buntut | 42000 | 27000 | porsi
Daging & Sate | Rawon Sapi | 28000 | 17000 | porsi
Daging & Sate | Bakso Sapi Komplit | 18000 | 10000 | porsi
Sayur & Lauk Pendamping | Tumis Kangkung | 12000 | 6000 | porsi
Sayur & Lauk Pendamping | Capcay Sayur | 16000 | 8500 | porsi
Sayur & Lauk Pendamping | Sayur Asem | 10000 | 5000 | porsi
Sayur & Lauk Pendamping | Sambal Terasi | 5000 | 2000 | porsi
Sayur & Lauk Pendamping | Tempe Goreng | 8000 | 4000 | porsi
Sayur & Lauk Pendamping | Tahu Goreng | 8000 | 4000 | porsi
Sayur & Lauk Pendamping | Telur Dadar | 10000 | 5500 | porsi
Sayur & Lauk Pendamping | Kerupuk Udang | 6000 | 3000 | porsi
Kopi | Espresso | 15000 | 6000 | cup
Kopi | Americano | 18000 | 7000 | cup
Kopi | Cafe Latte | 22000 | 9500 | cup
Kopi | Cappuccino | 22000 | 9500 | cup
Kopi | Kopi Susu Gula Aren | 20000 | 8500 | cup
Kopi | Kopi Tubruk | 12000 | 4500 | cup
Kopi | Vietnam Drip | 20000 | 8000 | cup
Kopi | Caramel Macchiato | 25000 | 11000 | cup
Kopi | Mocha Latte | 24000 | 10500 | cup
Kopi | Kopi Susu Pandan | 21000 | 9000 | cup
Minuman Non-Kopi | Es Teh Manis | 6000 | 2000 | gelas
Minuman Non-Kopi | Teh Panas | 5000 | 1500 | gelas
Minuman Non-Kopi | Es Jeruk | 10000 | 4500 | gelas
Minuman Non-Kopi | Jus Alpukat | 18000 | 9500 | gelas
Minuman Non-Kopi | Jus Mangga | 16000 | 8000 | gelas
Minuman Non-Kopi | Jus Buah Naga | 16000 | 8000 | gelas
Minuman Non-Kopi | Es Campur | 15000 | 7500 | gelas
Minuman Non-Kopi | Es Teler | 17000 | 9000 | gelas
Minuman Non-Kopi | Matcha Latte | 22000 | 10000 | cup
Minuman Non-Kopi | Coklat Klasik | 18000 | 8000 | cup
Minuman Non-Kopi | Lemon Tea | 12000 | 5000 | gelas
Minuman Non-Kopi | Air Mineral 600ml | 6000 | 3000 | botol
Snack & Dessert | Kentang Goreng | 18000 | 9000 | porsi
Snack & Dessert | Chicken Wings BBQ | 25000 | 14500 | porsi
Snack & Dessert | Roti Bakar Coklat Keju | 18000 | 9000 | porsi
Snack & Dessert | Pisang Goreng Keju | 15000 | 7000 | porsi
Snack & Dessert | Singkong Keju | 14000 | 6500 | porsi
Snack & Dessert | Dimsum Ayam 4 Pcs | 20000 | 11000 | porsi
Snack & Dessert | Spring Roll | 18000 | 9500 | porsi
Snack & Dessert | Cheesecake Slice | 25000 | 13500 | slice
Snack & Dessert | Brownies | 18000 | 9000 | slice
Snack & Dessert | Es Krim Vanilla | 15000 | 7000 | cup
"""

internal val TEMPLATE_RAW_GEROBAKAN = """
Minuman | Es Teh Manis | 5000 | 1800 | gelas
Minuman | Es Teh Jumbo | 7000 | 2500 | gelas
Minuman | Es Jeruk Peras | 8000 | 3800 | gelas
Minuman | Es Kopi Susu | 10000 | 4500 | gelas
Minuman | Kopi Hitam Sachet | 5000 | 2200 | gelas
Minuman | Es Coklat | 8000 | 3500 | gelas
Minuman | Es Matcha | 10000 | 4800 | gelas
Minuman | Es Milo | 8000 | 3800 | gelas
Minuman | Es Nutrisari | 5000 | 2200 | gelas
Minuman | Es Buah | 10000 | 5000 | gelas
Minuman | Es Kelapa Muda | 10000 | 5000 | gelas
Minuman | Es Degan | 8000 | 3500 | gelas
Minuman | Air Mineral 600ml | 5000 | 2800 | botol
Minuman | Teh Botol Sosro | 6000 | 3800 | botol
Gorengan | Bakwan Sayur | 2000 | 900 | pcs
Gorengan | Tempe Goreng | 2000 | 900 | pcs
Gorengan | Tahu Isi | 2500 | 1200 | pcs
Gorengan | Pisang Goreng | 2500 | 1200 | pcs
Gorengan | Singkong Goreng | 2000 | 800 | pcs
Gorengan | Ubi Goreng | 2000 | 800 | pcs
Gorengan | Risol Mayo | 3000 | 1600 | pcs
Gorengan | Lumpia Sayur | 3000 | 1500 | pcs
Gorengan | Cireng Bumbu Rujak | 8000 | 3800 | porsi
Gorengan | Cimol | 8000 | 3500 | porsi
Gorengan | Tahu Crispy | 8000 | 3800 | porsi
Gorengan | Jamur Crispy | 10000 | 5000 | porsi
Mie | Mie Goreng Telur | 12000 | 6500 | porsi
Mie | Mie Kuah Telur | 12000 | 6500 | porsi
Mie | Mie Ayam Biasa | 12000 | 6500 | porsi
Mie | Mie Ayam Bakso | 15000 | 8500 | porsi
Mie | Mie Ayam Pangsit | 15000 | 8500 | porsi
Mie | Seblak Komplit | 15000 | 8000 | porsi
Mie | Seblak Ceker | 17000 | 9500 | porsi
Mie | Mie Level Pedas | 12000 | 6000 | porsi
Mie | Kwetiau Goreng Kaki Lima | 15000 | 8000 | porsi
Mie | Bihun Goreng Telur | 12000 | 6000 | porsi
Nasi | Nasi Ayam Geprek | 13000 | 7500 | porsi
Nasi | Nasi Ayam Crispy | 14000 | 8000 | porsi
Nasi | Nasi Telur Dadar | 10000 | 5500 | porsi
Nasi | Nasi Goreng Telur | 13000 | 7000 | porsi
Nasi | Nasi Goreng Ayam Suwir | 15000 | 8500 | porsi
Nasi | Nasi Kucing Teri | 6000 | 3000 | bungkus
Nasi | Nasi Kucing Ayam | 7000 | 3800 | bungkus
Nasi | Nasi Jinggo Ayam | 10000 | 5500 | bungkus
Nasi | Nasi Campur Ekonomis | 12000 | 7000 | porsi
Nasi | Nasi Pecel Telur | 12000 | 6500 | porsi
Nasi | Nasi Lele Goreng | 14000 | 8000 | porsi
Nasi | Nasi Sate Ayam | 15000 | 8500 | porsi
Jajanan | Sosis Bakar | 8000 | 4000 | pcs
Jajanan | Bakso Bakar | 10000 | 5500 | porsi
Jajanan | Sate Usus | 3000 | 1500 | tusuk
Jajanan | Sate Telur Puyuh | 4000 | 2000 | tusuk
Jajanan | Cilok Bumbu Kacang | 8000 | 3800 | porsi
Jajanan | Batagor | 12000 | 6500 | porsi
Jajanan | Siomay Komplit | 12000 | 6500 | porsi
Jajanan Kekinian | Martabak Telur Mini | 10000 | 5500 | pcs
Jajanan Kekinian | Martabak Manis Coklat | 20000 | 11000 | loyang
Jajanan Kekinian | Roti Bakar Coklat | 10000 | 5000 | porsi
Jajanan Kekinian | Kebab Ayam | 15000 | 8000 | pcs
Jajanan Kekinian | Burger Ayam Ekonomis | 15000 | 8000 | pcs
"""

internal val TEMPLATE_RAW_JASA = """
Laundry Kiloan | Cuci Kering Kiloan | 6000 | 3000 | kg
Laundry Kiloan | Cuci Setrika Kiloan | 8000 | 4200 | kg
Laundry Kiloan | Setrika Saja Kiloan | 5000 | 2500 | kg
Laundry Kiloan | Cuci Lipat Kiloan | 7000 | 3600 | kg
Laundry Kiloan | Laundry Pakaian Bayi | 12000 | 6500 | kg
Laundry Kiloan | Laundry Gorden | 15000 | 8000 | kg
Laundry Kiloan | Laundry Karpet Tipis | 20000 | 11000 | kg
Laundry Kiloan | Laundry Boneka Kiloan | 15000 | 8000 | kg
Laundry Satuan | Cuci Kemeja Satuan | 10000 | 5000 | pcs
Laundry Satuan | Cuci Jas | 35000 | 18000 | pcs
Laundry Satuan | Cuci Gaun | 40000 | 21000 | pcs
Laundry Satuan | Cuci Kebaya | 35000 | 18000 | pcs
Laundry Satuan | Cuci Bed Cover | 30000 | 16000 | pcs
Laundry Satuan | Cuci Selimut | 20000 | 10000 | pcs
Laundry Satuan | Cuci Sepatu | 25000 | 12000 | pasang
Laundry Satuan | Cuci Tas | 30000 | 15000 | pcs
Laundry Satuan | Cuci Helm | 20000 | 9000 | pcs
Laundry Satuan | Cuci Jaket Kulit | 45000 | 24000 | pcs
Laundry Satuan | Cuci Sajadah | 10000 | 5000 | pcs
Laundry Satuan | Cuci Mukena | 12000 | 6000 | pcs
Laundry Express | Express 24 Jam Kiloan | 12000 | 6500 | kg
Laundry Express | Express 12 Jam Kiloan | 15000 | 8000 | kg
Laundry Express | Express 6 Jam Kiloan | 18000 | 10000 | kg
Laundry Express | Express 3 Jam Kiloan | 22000 | 12500 | kg
Laundry Express | Express Satuan Jas | 50000 | 27000 | pcs
Laundry Express | Antar Jemput Laundry | 10000 | 5000 | layanan
Salon & Barber | Potong Rambut Pria | 25000 | 10000 | layanan
Salon & Barber | Potong Rambut Wanita | 40000 | 17000 | layanan
Salon & Barber | Potong Rambut Anak | 20000 | 8000 | layanan
Salon & Barber | Cukur Jenggot | 15000 | 6000 | layanan
Salon & Barber | Keramas Blow | 30000 | 13000 | layanan
Salon & Barber | Creambath | 60000 | 28000 | layanan
Salon & Barber | Hair Spa | 80000 | 38000 | layanan
Salon & Barber | Smoothing Rambut | 250000 | 130000 | layanan
Salon & Barber | Rebonding Rambut | 200000 | 105000 | layanan
Salon & Barber | Pewarnaan Rambut | 180000 | 95000 | layanan
Salon & Barber | Facial Wajah | 80000 | 35000 | layanan
Salon & Barber | Make Up Wisuda | 150000 | 65000 | layanan
Bengkel & Servis | Tambal Ban Motor | 20000 | 8000 | layanan
Bengkel & Servis | Ganti Oli Motor Jasa | 15000 | 6000 | layanan
Bengkel & Servis | Servis Ringan Motor | 50000 | 22000 | layanan
Bengkel & Servis | Servis CVT Matic | 60000 | 27000 | layanan
Bengkel & Servis | Ganti Kampas Rem Jasa | 25000 | 10000 | layanan
Bengkel & Servis | Ganti Busi Jasa | 15000 | 6000 | layanan
Bengkel & Servis | Setel Rantai Motor | 15000 | 6000 | layanan
Bengkel & Servis | Cuci Karburator | 40000 | 18000 | layanan
Bengkel & Servis | Ganti Aki Jasa | 20000 | 8000 | layanan
Bengkel & Servis | Servis AC Rumah | 150000 | 70000 | layanan
Bengkel & Servis | Isi Freon AC | 250000 | 140000 | layanan
Bengkel & Servis | Servis Kulkas Ringan | 150000 | 70000 | layanan
Fotokopi, Jahit & Cuci Kendaraan | Fotokopi Hitam Putih | 500 | 250 | lembar
Fotokopi, Jahit & Cuci Kendaraan | Fotokopi Warna | 1500 | 800 | lembar
Fotokopi, Jahit & Cuci Kendaraan | Print Hitam Putih | 1000 | 500 | lembar
Fotokopi, Jahit & Cuci Kendaraan | Print Warna | 2500 | 1400 | lembar
Fotokopi, Jahit & Cuci Kendaraan | Jilid Spiral | 15000 | 7000 | pcs
Fotokopi, Jahit & Cuci Kendaraan | Laminating A4 | 10000 | 5000 | lembar
Fotokopi, Jahit & Cuci Kendaraan | Permak Celana | 20000 | 9000 | pcs
Fotokopi, Jahit & Cuci Kendaraan | Potong Celana | 15000 | 6500 | pcs
Fotokopi, Jahit & Cuci Kendaraan | Cuci Motor | 15000 | 6500 | layanan
Fotokopi, Jahit & Cuci Kendaraan | Cuci Mobil | 40000 | 18000 | layanan
"""

internal val TEMPLATE_RAW_KONTER = """
Pulsa | Pulsa Telkomsel 5.000 | 7000 | 6200 | transaksi
Pulsa | Pulsa Telkomsel 10.000 | 12000 | 10700 | transaksi
Pulsa | Pulsa Telkomsel 20.000 | 22000 | 20200 | transaksi
Pulsa | Pulsa Telkomsel 50.000 | 52000 | 49700 | transaksi
Pulsa | Pulsa Indosat 5.000 | 7000 | 6100 | transaksi
Pulsa | Pulsa Indosat 10.000 | 11500 | 10400 | transaksi
Pulsa | Pulsa Indosat 25.000 | 27000 | 24900 | transaksi
Pulsa | Pulsa XL 5.000 | 7000 | 6100 | transaksi
Pulsa | Pulsa XL 10.000 | 11500 | 10400 | transaksi
Pulsa | Pulsa XL 25.000 | 27000 | 24900 | transaksi
Pulsa | Pulsa Tri 10.000 | 11500 | 10300 | transaksi
Pulsa | Pulsa Smartfren 10.000 | 11500 | 10400 | transaksi
Paket Data | Paket Data Telkomsel 3GB 30 Hari | 25000 | 22000 | transaksi
Paket Data | Paket Data Telkomsel 10GB 30 Hari | 55000 | 50000 | transaksi
Paket Data | Paket Data Telkomsel 25GB 30 Hari | 95000 | 88000 | transaksi
Paket Data | Paket Data Indosat 3GB 30 Hari | 22000 | 19000 | transaksi
Paket Data | Paket Data Indosat 10GB 30 Hari | 50000 | 45000 | transaksi
Paket Data | Paket Data Indosat 25GB 30 Hari | 85000 | 78000 | transaksi
Paket Data | Paket Data XL 5GB 30 Hari | 30000 | 26000 | transaksi
Paket Data | Paket Data XL 15GB 30 Hari | 60000 | 54000 | transaksi
Paket Data | Paket Data XL 30GB 30 Hari | 95000 | 87000 | transaksi
Paket Data | Paket Data Tri 5GB 30 Hari | 25000 | 21500 | transaksi
Paket Data | Paket Data Tri 15GB 30 Hari | 50000 | 45000 | transaksi
Paket Data | Paket Data Smartfren Unlimited | 80000 | 73000 | transaksi
Paket Data | Voucher Data Telkomsel 2GB | 15000 | 12500 | pcs
Paket Data | Voucher Data Indosat 3GB | 18000 | 15000 | pcs
Token Listrik | Token Listrik 20.000 | 22000 | 20200 | transaksi
Token Listrik | Token Listrik 50.000 | 52000 | 50200 | transaksi
Token Listrik | Token Listrik 100.000 | 102000 | 100200 | transaksi
Token Listrik | Token Listrik 200.000 | 202000 | 200200 | transaksi
Token Listrik | Token Listrik 500.000 | 502000 | 500200 | transaksi
Token Listrik | Bayar Tagihan Listrik Pascabayar | 5000 | 2500 | transaksi
Top Up E-Wallet & Game | Top Up DANA 10.000 | 12000 | 10200 | transaksi
Top Up E-Wallet & Game | Top Up DANA 50.000 | 52000 | 50200 | transaksi
Top Up E-Wallet & Game | Top Up OVO 10.000 | 12000 | 10200 | transaksi
Top Up E-Wallet & Game | Top Up OVO 50.000 | 52000 | 50200 | transaksi
Top Up E-Wallet & Game | Top Up GoPay 10.000 | 12000 | 10200 | transaksi
Top Up E-Wallet & Game | Top Up GoPay 50.000 | 52000 | 50200 | transaksi
Top Up E-Wallet & Game | Top Up ShopeePay 10.000 | 12000 | 10200 | transaksi
Top Up E-Wallet & Game | Top Up ShopeePay 50.000 | 52000 | 50200 | transaksi
Top Up E-Wallet & Game | Diamond Mobile Legends 86 | 20000 | 17500 | transaksi
Top Up E-Wallet & Game | Diamond Mobile Legends 172 | 40000 | 35500 | transaksi
Top Up E-Wallet & Game | Diamond Free Fire 70 | 10000 | 8500 | transaksi
Top Up E-Wallet & Game | Diamond Free Fire 355 | 50000 | 44000 | transaksi
Top Up E-Wallet & Game | UC PUBG Mobile 60 | 15000 | 13000 | transaksi
Top Up E-Wallet & Game | Voucher Google Play 20.000 | 22000 | 20000 | transaksi
Kartu Perdana | Kartu Perdana Telkomsel | 15000 | 10000 | pcs
Kartu Perdana | Kartu Perdana Indosat | 12000 | 8000 | pcs
Kartu Perdana | Kartu Perdana XL | 12000 | 8000 | pcs
Kartu Perdana | Kartu Perdana Tri | 10000 | 6500 | pcs
Kartu Perdana | Kartu Perdana Smartfren | 15000 | 10000 | pcs
Kartu Perdana | Kartu Perdana By.U | 20000 | 15000 | pcs
Kartu Perdana | Kartu Data Telkomsel 10GB | 55000 | 47000 | pcs
Kartu Perdana | Kartu Data Indosat 10GB | 50000 | 42000 | pcs
Kartu Perdana | Kartu Data XL 15GB | 60000 | 51000 | pcs
Kartu Perdana | Jasa Registrasi Kartu | 5000 | 1500 | layanan
Aksesoris HP | Kabel Data Type-C | 20000 | 10000 | pcs
Aksesoris HP | Kabel Data Micro USB | 15000 | 7500 | pcs
Aksesoris HP | Kabel Data Lightning | 25000 | 13000 | pcs
Aksesoris HP | Charger Fast Charging 20W | 65000 | 38000 | pcs
Aksesoris HP | Kepala Charger 10W | 35000 | 19000 | pcs
Aksesoris HP | Power Bank 10000mAh | 120000 | 80000 | pcs
Aksesoris HP | Earphone Kabel | 25000 | 13000 | pcs
Aksesoris HP | TWS Bluetooth | 120000 | 75000 | pcs
Aksesoris HP | Casing HP Silikon | 25000 | 12000 | pcs
Aksesoris HP | Casing HP Anti Crack | 20000 | 9500 | pcs
Aksesoris HP | Tempered Glass | 20000 | 9000 | pcs
Aksesoris HP | Jasa Pasang Tempered Glass | 10000 | 3000 | layanan
Aksesoris HP | Holder HP Motor | 45000 | 26000 | pcs
Aksesoris HP | Holder HP Mobil | 40000 | 23000 | pcs
Aksesoris HP | Tripod HP Mini | 50000 | 30000 | pcs
Aksesoris HP | Ring Light 26cm | 120000 | 75000 | pcs
Aksesoris HP | Memory Card 32GB | 65000 | 45000 | pcs
Aksesoris HP | Flashdisk OTG 32GB | 70000 | 48000 | pcs
Aksesoris HP | OTG Type-C | 15000 | 7000 | pcs
Aksesoris HP | Pop Socket HP | 10000 | 4500 | pcs
Servis Ringan | Ganti LCD HP Jasa | 100000 | 45000 | layanan
Servis Ringan | Ganti Baterai HP Jasa | 75000 | 35000 | layanan
Servis Ringan | Ganti Konektor Cas Jasa | 75000 | 35000 | layanan
Servis Ringan | Ganti Speaker HP Jasa | 60000 | 28000 | layanan
Servis Ringan | Ganti Tombol Power Jasa | 50000 | 22000 | layanan
Servis Ringan | Flash Ulang HP | 75000 | 30000 | layanan
Servis Ringan | Buka Pola Lupa PIN | 100000 | 40000 | layanan
Servis Ringan | Pindah Data HP | 50000 | 20000 | layanan
Servis Ringan | Bersihkan HP Kena Air | 100000 | 45000 | layanan
Servis Ringan | Cek Kerusakan HP | 25000 | 10000 | layanan
Transfer & Tarik Tunai | Transfer Bank di Bawah 500 Ribu | 5000 | 2000 | transaksi
Transfer & Tarik Tunai | Transfer Bank 500 Ribu - 1 Juta | 7500 | 3000 | transaksi
Transfer & Tarik Tunai | Transfer Bank 1 - 5 Juta | 10000 | 4000 | transaksi
Transfer & Tarik Tunai | Transfer Bank di Atas 5 Juta | 15000 | 6000 | transaksi
Transfer & Tarik Tunai | Tarik Tunai di Bawah 500 Ribu | 5000 | 2000 | transaksi
Transfer & Tarik Tunai | Tarik Tunai 500 Ribu - 1 Juta | 7500 | 3000 | transaksi
Transfer & Tarik Tunai | Tarik Tunai 1 - 5 Juta | 10000 | 4000 | transaksi
Transfer & Tarik Tunai | Setor Tunai E-Wallet | 5000 | 2000 | transaksi
"""
