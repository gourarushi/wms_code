# 📦 Pickingprozess Assessment (WMS)

## 🕒 Bearbeitungszeit: ca. 45 Minuten

## 🎯 Ziel
Modellieren Sie eine Komponente des Kommissionierprozesses in einem Warehouse Management System (WMS) mit dem Chain of Responsibility Pattern.

## 🧾 Hintergrund
Eine Pickliste enthält mehrere Reservierungen, die auf eine vom Benutzer angelegte Ziel-Trägereinheit (CarrierUnit) umgebucht werden sollen. Jeder Pick besteht aus mehreren Prüf- und Buchungsschritten.

Die Reihenfolge dieser Schritte soll **zur Laufzeit konfigurierbar** sein.

## 🧩 Aufgabe
Implementieren Sie eine Chain of Responsibility zur Bearbeitung **einer einzelnen Reservierung**, bestehend aus folgenden Schritten:

### 🔹 Schritt 1: Artikelprüfung
Prüfen Sie, ob der Artikel der Reservierung mit dem des Bestands übereinstimmt.

### 🔹 Schritt 2: Mengenprüfung
Prüfen Sie, ob die reservierte Menge <= der Bestandsmenge ist.

### 🔹 Schritt 3: Trägertyp-Kompatibilität
Artikel dürfen nur auf bestimmte Trägertypen umgebucht werden:
- `P-` → nur auf `PALLET`
- `S-` → auf `SMALL_BIN` oder `TROLLEY`

### 🔹 Schritt 4: Umbuchung
Reduzieren Sie die Menge auf der Ursprungs-CarrierUnit und erhöhen Sie die Menge (oder fügen Sie eine neue Stock-Position hinzu) auf der Ziel-CarrierUnit.

## 📦 Gegeben

- Interface: `PickProcessHandler`
- Executor: `PickProcessChain`
- Domänenobjekte: `Article`, `Stock`, `CarrierUnit`, `Reservation`, `CarrierType`

## 🧪 Was zu tun ist

- Implementieren Sie konkrete `PickProcessHandler` für jeden Schritt.
- Erstellen Sie Testdaten und führen Sie die Kette in einem Unit-Test aus.
- Optional: Logging mit Log4j, JMS für `PickConfirmed`.

## ▶️ Build & Test

```bash
mvn clean install