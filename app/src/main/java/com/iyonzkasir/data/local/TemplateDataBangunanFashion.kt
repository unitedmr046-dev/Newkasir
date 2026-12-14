package com.iyonzkasir.data.local

internal val TEMPLATE_RAW_BANGUNAN = """
Semen Pasir Bata | Semen Portland 40 kg | 58000 | 52000 | sak
Semen Pasir Bata | Semen Portland 50 kg | 72000 | 65000 | sak
Semen Pasir Bata | Semen Putih 40 kg | 98000 | 88000 | sak
Semen Pasir Bata | Pasir Beton | 280000 | 230000 | kubik
Semen Pasir Bata | Pasir Pasang | 240000 | 195000 | kubik
Semen Pasir Bata | Pasir Urug | 180000 | 140000 | kubik
Semen Pasir Bata | Batu Split 1-2 | 320000 | 265000 | kubik
Semen Pasir Bata | Batu Split 2-3 | 300000 | 250000 | kubik
Semen Pasir Bata | Bata Merah | 900 | 650 | pcs
Semen Pasir Bata | Batako 10x20x40 | 4500 | 3400 | pcs
Semen Pasir Bata | Bata Ringan AAC 60x20x10 | 10500 | 8500 | pcs
Semen Pasir Bata | Perekat Bata Ringan 40 kg | 95000 | 82000 | sak
Semen Pasir Bata | Plester Instan 40 kg | 88000 | 76000 | sak
Semen Pasir Bata | Acian Instan 40 kg | 92000 | 80000 | sak
Besi Baja Ringan | Besi Beton Polos 6 mm | 38000 | 32000 | batang
Besi Baja Ringan | Besi Beton Polos 8 mm | 62000 | 54000 | batang
Besi Baja Ringan | Besi Beton Polos 10 mm | 95000 | 83000 | batang
Besi Baja Ringan | Besi Beton Polos 12 mm | 135000 | 118000 | batang
Besi Baja Ringan | Besi Beton Ulir 10 mm | 102000 | 90000 | batang
Besi Baja Ringan | Besi Beton Ulir 13 mm | 168000 | 148000 | batang
Besi Baja Ringan | Besi Beton Ulir 16 mm | 255000 | 225000 | batang
Besi Baja Ringan | Wiremesh M6 | 385000 | 340000 | lembar
Besi Baja Ringan | Wiremesh M8 | 650000 | 580000 | lembar
Besi Baja Ringan | Baja Ringan Kanal C 75 | 98000 | 84000 | batang
Besi Baja Ringan | Reng Baja Ringan 30 | 42000 | 35000 | batang
Besi Baja Ringan | Hollow Galvalum 2x4 | 38000 | 31000 | batang
Besi Baja Ringan | Hollow Galvalum 4x4 | 52000 | 43000 | batang
Besi Baja Ringan | Kawat Bendrat | 18000 | 14000 | kg
Kayu Triplek | Triplek 3 mm 122x244 | 58000 | 48000 | lembar
Kayu Triplek | Triplek 6 mm 122x244 | 98000 | 84000 | lembar
Kayu Triplek | Triplek 9 mm 122x244 | 135000 | 116000 | lembar
Kayu Triplek | Triplek 12 mm 122x244 | 178000 | 154000 | lembar
Kayu Triplek | Triplek 18 mm 122x244 | 265000 | 232000 | lembar
Kayu Triplek | Multiplek Melamin 18 mm | 385000 | 340000 | lembar
Kayu Triplek | Blockboard 18 mm | 315000 | 275000 | lembar
Kayu Triplek | MDF 9 mm 122x244 | 155000 | 134000 | lembar
Kayu Triplek | Kayu Kaso 4x6 | 38000 | 30000 | batang
Kayu Triplek | Kayu Balok 6x12 | 115000 | 96000 | batang
Kayu Triplek | Papan Kayu 2x20 | 68000 | 56000 | lembar
Kayu Triplek | Lis Kayu Profil | 18000 | 13000 | batang
Pipa Sanitair | Pipa PVC AW 1/2 inch | 28000 | 22000 | batang
Pipa Sanitair | Pipa PVC AW 3/4 inch | 38000 | 30000 | batang
Pipa Sanitair | Pipa PVC AW 1 inch | 52000 | 42000 | batang
Pipa Sanitair | Pipa PVC AW 2 inch | 95000 | 79000 | batang
Pipa Sanitair | Pipa PVC AW 3 inch | 165000 | 140000 | batang
Pipa Sanitair | Pipa PVC AW 4 inch | 235000 | 202000 | batang
Pipa Sanitair | Pipa PVC D 4 inch | 155000 | 130000 | batang
Pipa Sanitair | Knee PVC 1/2 inch | 4500 | 3000 | pcs
Pipa Sanitair | Tee PVC 1/2 inch | 5500 | 3800 | pcs
Pipa Sanitair | Sambungan Lurus PVC 1/2 inch | 4000 | 2600 | pcs
Pipa Sanitair | Stop Kran 1/2 inch | 28000 | 20000 | pcs
Pipa Sanitair | Kran Air Tembok | 45000 | 33000 | pcs
Pipa Sanitair | Shower Mandi Set | 125000 | 95000 | pcs
Pipa Sanitair | Closet Duduk | 1250000 | 1050000 | pcs
Pipa Sanitair | Closet Jongkok | 285000 | 235000 | pcs
Pipa Sanitair | Wastafel Keramik | 385000 | 320000 | pcs
Cat Waterproofing | Cat Tembok Interior 5 kg | 115000 | 96000 | pcs
Cat Waterproofing | Cat Tembok Interior 25 kg | 485000 | 425000 | pcs
Cat Waterproofing | Cat Tembok Eksterior 5 kg | 185000 | 158000 | pcs
Cat Waterproofing | Cat Tembok Eksterior 25 kg | 795000 | 700000 | pcs
Cat Waterproofing | Cat Dasar Plamir 5 kg | 65000 | 52000 | pcs
Cat Waterproofing | Cat Kayu Besi 1 kg | 78000 | 65000 | pcs
Cat Waterproofing | Cat Kayu Besi 0.5 kg | 45000 | 36000 | pcs
Cat Waterproofing | Thinner 1 liter | 32000 | 25000 | liter
Cat Waterproofing | Waterproofing 4 kg | 215000 | 182000 | pcs
Cat Waterproofing | Waterproofing 20 kg | 875000 | 770000 | pcs
Cat Waterproofing | Membran Bakar Roll | 485000 | 420000 | pcs
Cat Waterproofing | Sealant Silicone Tube | 38000 | 29000 | pcs
Cat Waterproofing | Lem Kayu 600 gram | 42000 | 33000 | pcs
Cat Waterproofing | Vernis Kayu 1 liter | 68000 | 55000 | liter
Listrik Kabel | Kabel NYM 2x1.5 mm 50 m | 385000 | 335000 | pcs
Listrik Kabel | Kabel NYM 2x2.5 mm 50 m | 565000 | 495000 | pcs
Listrik Kabel | Kabel NYA 1.5 mm 100 m | 325000 | 282000 | pcs
Listrik Kabel | Kabel Serabut 2x0.75 mm | 6500 | 4600 | meter
Listrik Kabel | Saklar Tunggal | 18000 | 12500 | pcs
Listrik Kabel | Saklar Ganda | 26000 | 18500 | pcs
Listrik Kabel | Stop Kontak Dinding | 22000 | 15500 | pcs
Listrik Kabel | Stop Kontak 4 Lubang Kabel 3 m | 68000 | 52000 | pcs
Listrik Kabel | MCB 6 Ampere | 52000 | 40000 | pcs
Listrik Kabel | MCB 10 Ampere | 52000 | 40000 | pcs
Listrik Kabel | Box MCB 8 Group | 85000 | 67000 | pcs
Listrik Kabel | Lampu LED Bulb 9 Watt | 28000 | 20000 | pcs
Listrik Kabel | Lampu LED Bulb 18 Watt | 52000 | 39000 | pcs
Listrik Kabel | Fitting Lampu Gantung | 12000 | 8000 | pcs
Keramik Granit | Keramik Lantai 40x40 | 58000 | 48000 | dus
Keramik Granit | Keramik Lantai 50x50 | 78000 | 66000 | dus
Keramik Granit | Keramik Lantai 60x60 | 125000 | 106000 | dus
Keramik Granit | Keramik Dinding 25x40 | 72000 | 60000 | dus
Keramik Granit | Keramik Dinding 30x60 | 115000 | 97000 | dus
Keramik Granit | Granit Lantai 60x60 | 185000 | 158000 | dus
Keramik Granit | Granit Lantai 80x80 | 285000 | 246000 | dus
Keramik Granit | Keramik Kamar Mandi 25x25 | 52000 | 43000 | dus
Keramik Granit | Nat Keramik 1 kg | 18000 | 13500 | pcs
Keramik Granit | Perekat Keramik 25 kg | 85000 | 72000 | sak
Keramik Granit | Plin Keramik 10x40 | 12000 | 8500 | pcs
Keramik Granit | Stepnosing Keramik | 28000 | 21000 | pcs
Paku Baut | Paku Kayu 5 cm | 18000 | 14000 | kg
Paku Baut | Paku Kayu 7 cm | 18000 | 14000 | kg
Paku Baut | Paku Kayu 10 cm | 18000 | 14000 | kg
Paku Baut | Paku Beton 5 cm | 28000 | 22000 | kg
Paku Baut | Paku Seng Payung | 32000 | 25500 | kg
Paku Baut | Sekrup Gypsum 1 inch | 45000 | 36000 | dus
Paku Baut | Sekrup Baja Ringan | 65000 | 53000 | dus
Paku Baut | Baut Roofing 12x50 | 85000 | 70000 | dus
Paku Baut | Fisher S6 + Sekrup | 18000 | 13000 | dus
Paku Baut | Dynabolt 10 mm | 8000 | 5500 | pcs
Paku Baut | Engsel Pintu 4 inch | 35000 | 26000 | pcs
Paku Baut | Grendel Pintu | 28000 | 20500 | pcs
Alat Tukang | Palu Kambing | 65000 | 50000 | pcs
Alat Tukang | Meteran 5 m | 38000 | 28000 | pcs
Alat Tukang | Meteran 7.5 m | 58000 | 45000 | pcs
Alat Tukang | Waterpass 60 cm | 78000 | 61000 | pcs
Alat Tukang | Gerinda Tangan 4 inch | 385000 | 325000 | pcs
Alat Tukang | Bor Listrik 10 mm | 365000 | 305000 | pcs
Alat Tukang | Bor Cordless 12 Volt | 485000 | 410000 | pcs
Alat Tukang | Mata Bor Beton Set | 85000 | 66000 | pcs
Alat Tukang | Gergaji Kayu Manual | 68000 | 52000 | pcs
Alat Tukang | Tang Kombinasi 8 inch | 58000 | 44000 | pcs
Alat Tukang | Obeng Set 6 pcs | 65000 | 50000 | pcs
Alat Tukang | Kunci Inggris 10 inch | 78000 | 61000 | pcs
Alat Tukang | Sendok Semen | 28000 | 20000 | pcs
Alat Tukang | Roskam Kayu | 22000 | 15500 | pcs
Alat Tukang | Kuas Cat 3 inch | 18000 | 12500 | pcs
Alat Tukang | Roll Cat Tembok | 32000 | 23500 | pcs
Atap Plafon | Genteng Keramik | 8500 | 6500 | pcs
Atap Plafon | Genteng Beton Flat | 9500 | 7400 | pcs
Atap Plafon | Genteng Metal Pasir | 78000 | 65000 | lembar
Atap Plafon | Spandek Galvalum 0.3 mm | 68000 | 56000 | meter
Atap Plafon | Spandek Pasir | 95000 | 80000 | meter
Atap Plafon | Asbes Gelombang | 58000 | 47000 | lembar
Atap Plafon | Nok Genteng Metal | 45000 | 35500 | pcs
Atap Plafon | Talang Air PVC | 85000 | 70000 | batang
Atap Plafon | Plafon Gypsum 9 mm | 68000 | 56000 | lembar
Atap Plafon | Plafon PVC | 115000 | 96000 | lembar
Atap Plafon | Hollow Plafon 2x4 | 28000 | 22000 | batang
Atap Plafon | Cornice Gypsum | 35000 | 26500 | batang
Pintu Jendela | Pintu Kayu Panel | 850000 | 720000 | pcs
Pintu Jendela | Pintu PVC Kamar Mandi | 385000 | 320000 | pcs
Pintu Jendela | Pintu Aluminium Kaca | 1250000 | 1080000 | pcs
Pintu Jendela | Kusen Kayu Pintu | 385000 | 320000 | pcs
Pintu Jendela | Kusen Aluminium 3 inch | 65000 | 53000 | meter
Pintu Jendela | Jendela Aluminium Kaca 60x120 | 685000 | 585000 | pcs
Pintu Jendela | Kaca Polos 5 mm | 185000 | 155000 | lembar
Pintu Jendela | Handle Pintu Set | 125000 | 98000 | pcs
Pintu Jendela | Kunci Pintu Silinder | 145000 | 116000 | pcs
Pintu Jendela | Gembok 50 mm | 58000 | 44000 | pcs
Pintu Jendela | Rel Pintu Geser | 185000 | 152000 | pcs
Pintu Jendela | Ventilasi Roster Beton | 18000 | 13000 | pcs
"""

internal val TEMPLATE_RAW_FASHION = """
Kaos | Kaos Polos Katun S | 55000 | 38000 | pcs
Kaos | Kaos Polos Katun M | 55000 | 38000 | pcs
Kaos | Kaos Polos Katun L | 58000 | 40000 | pcs
Kaos | Kaos Polos Katun XL | 62000 | 43000 | pcs
Kaos | Kaos Polos Katun XXL | 68000 | 48000 | pcs
Kaos | Kaos Sablon Distro M | 85000 | 58000 | pcs
Kaos | Kaos Sablon Distro L | 85000 | 58000 | pcs
Kaos | Kaos Sablon Distro XL | 90000 | 62000 | pcs
Kaos | Kaos Polo Kerah M | 95000 | 66000 | pcs
Kaos | Kaos Polo Kerah L | 95000 | 66000 | pcs
Kaos | Kaos Lengan Panjang L | 78000 | 54000 | pcs
Kaos | Kaos Oversize | 88000 | 60000 | pcs
Kemeja | Kemeja Flanel M | 125000 | 88000 | pcs
Kemeja | Kemeja Flanel L | 125000 | 88000 | pcs
Kemeja | Kemeja Flanel XL | 132000 | 93000 | pcs
Kemeja | Kemeja Formal Putih M | 135000 | 95000 | pcs
Kemeja | Kemeja Formal Putih L | 135000 | 95000 | pcs
Kemeja | Kemeja Formal Putih XL | 142000 | 100000 | pcs
Kemeja | Kemeja Batik Lengan Pendek L | 145000 | 102000 | pcs
Kemeja | Kemeja Batik Lengan Panjang L | 165000 | 118000 | pcs
Kemeja | Kemeja Koko M | 115000 | 80000 | pcs
Kemeja | Kemeja Koko L | 115000 | 80000 | pcs
Celana | Celana Jeans Slim 28 | 185000 | 132000 | pcs
Celana | Celana Jeans Slim 30 | 185000 | 132000 | pcs
Celana | Celana Jeans Slim 32 | 192000 | 138000 | pcs
Celana | Celana Jeans Slim 34 | 198000 | 143000 | pcs
Celana | Celana Chino Panjang 30 | 155000 | 108000 | pcs
Celana | Celana Chino Panjang 32 | 155000 | 108000 | pcs
Celana | Celana Chino Panjang 34 | 162000 | 114000 | pcs
Celana | Celana Bahan Formal 32 | 165000 | 116000 | pcs
Celana | Celana Pendek Cargo | 115000 | 80000 | pcs
Celana | Celana Pendek Santai | 68000 | 45000 | pcs
Celana | Celana Kulot Wanita | 95000 | 65000 | pcs
Celana | Rok Panjang Wanita | 105000 | 73000 | pcs
Gamis Hijab | Gamis Syari M | 185000 | 132000 | pcs
Gamis Hijab | Gamis Syari L | 185000 | 132000 | pcs
Gamis Hijab | Gamis Syari XL | 198000 | 143000 | pcs
Gamis Hijab | Gamis Brokat Premium | 285000 | 210000 | pcs
Gamis Hijab | Dress Muslimah Casual | 155000 | 108000 | pcs
Gamis Hijab | Tunik Wanita | 125000 | 86000 | pcs
Gamis Hijab | Blouse Wanita | 98000 | 66000 | pcs
Gamis Hijab | Hijab Segi Empat Voal | 35000 | 22000 | pcs
Gamis Hijab | Hijab Pashmina Ceruty | 45000 | 30000 | pcs
Gamis Hijab | Hijab Bergo Instan | 55000 | 37000 | pcs
Gamis Hijab | Ciput Hijab | 18000 | 11000 | pcs
Gamis Hijab | Mukena Dewasa | 165000 | 118000 | pcs
Pakaian Anak | Kaos Anak 2 Tahun | 42000 | 28000 | pcs
Pakaian Anak | Kaos Anak 4 Tahun | 45000 | 30000 | pcs
Pakaian Anak | Kaos Anak 6 Tahun | 48000 | 32500 | pcs
Pakaian Anak | Setelan Anak Laki-laki | 78000 | 54000 | pcs
Pakaian Anak | Setelan Anak Perempuan | 82000 | 57000 | pcs
Pakaian Anak | Dress Anak Perempuan | 95000 | 66000 | pcs
Pakaian Anak | Celana Jeans Anak | 98000 | 68000 | pcs
Pakaian Anak | Piyama Anak | 68000 | 46000 | pcs
Pakaian Anak | Baju Koko Anak | 85000 | 58000 | pcs
Pakaian Anak | Gamis Anak | 115000 | 80000 | pcs
Pakaian Anak | Jaket Anak | 125000 | 88000 | pcs
Pakaian Anak | Seragam Sekolah SD Set | 135000 | 96000 | pcs
Pakaian Dalam | Kaos Dalam Pria M | 28000 | 18000 | pcs
Pakaian Dalam | Kaos Dalam Pria L | 30000 | 19500 | pcs
Pakaian Dalam | Celana Dalam Pria Isi 3 | 55000 | 37000 | pcs
Pakaian Dalam | Celana Dalam Wanita Isi 3 | 52000 | 35000 | pcs
Pakaian Dalam | Bra Wanita 34 | 58000 | 39000 | pcs
Pakaian Dalam | Bra Wanita 36 | 58000 | 39000 | pcs
Pakaian Dalam | Bra Wanita 38 | 62000 | 42000 | pcs
Pakaian Dalam | Boxer Pria | 45000 | 30000 | pcs
Pakaian Dalam | Legging Wanita | 48000 | 32000 | pcs
Pakaian Dalam | Kaos Kaki Isi 3 Pasang | 35000 | 23000 | pcs
Sepatu Sandal | Sepatu Sneakers 39 | 245000 | 178000 | pcs
Sepatu Sandal | Sepatu Sneakers 40 | 245000 | 178000 | pcs
Sepatu Sandal | Sepatu Sneakers 41 | 245000 | 178000 | pcs
Sepatu Sandal | Sepatu Sneakers 42 | 252000 | 184000 | pcs
Sepatu Sandal | Sepatu Sneakers 43 | 252000 | 184000 | pcs
Sepatu Sandal | Sepatu Sekolah Hitam 38 | 145000 | 102000 | pcs
Sepatu Sandal | Sepatu Sekolah Hitam 40 | 152000 | 108000 | pcs
Sepatu Sandal | Sepatu Pantofel Pria 42 | 285000 | 210000 | pcs
Sepatu Sandal | Sandal Jepit | 25000 | 16000 | pcs
Sepatu Sandal | Sandal Gunung | 125000 | 88000 | pcs
Sepatu Sandal | Sandal Wanita Wedges | 135000 | 95000 | pcs
Sepatu Sandal | Sepatu Flat Wanita | 115000 | 80000 | pcs
Aksesoris | Topi Baseball | 45000 | 29000 | pcs
Aksesoris | Ikat Pinggang Kulit | 68000 | 46000 | pcs
Aksesoris | Dompet Pria | 85000 | 58000 | pcs
Aksesoris | Tas Selempang Pria | 115000 | 80000 | pcs
Aksesoris | Tas Wanita | 165000 | 118000 | pcs
Aksesoris | Ransel Sekolah | 145000 | 102000 | pcs
Aksesoris | Kacamata Fashion | 58000 | 37000 | pcs
Aksesoris | Jam Tangan Fashion | 125000 | 86000 | pcs
Aksesoris | Syal Rajut | 48000 | 31500 | pcs
Aksesoris | Sarung Tangan Motor | 42000 | 27500 | pcs
Aksesoris | Masker Kain Isi 3 | 25000 | 15500 | pcs
Aksesoris | Bros Hijab | 20000 | 12000 | pcs
"""
