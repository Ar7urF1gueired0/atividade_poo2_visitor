import java.util.List;

// Interface do visitor
interface RelatorioVisitor {
    void visit(RelatorioA relatorioA);
    void visit(RelatorioB relatorioB);
    void visit(RelatorioC relatorioC);
}

// Interface dos relatorios
interface Relatorio {
    void accept(RelatorioVisitor visitor);
}

// Relatórios concretos (A, B, C)

class RelatorioA implements Relatorio {
    public String getDadosA() { return "Relatório A"; }
    
    @Override
    public void accept(RelatorioVisitor visitor) {
        visitor.visit(this);
    }
}

class RelatorioB implements Relatorio {
    public String getDadosB() { return "Relatório B"; }

    @Override
    public void accept(RelatorioVisitor visitor) {
        visitor.visit(this);
    }
}

class RelatorioC implements Relatorio {
    public String getDadosC() { return "Relatório C"; }

    @Override
    public void accept(RelatorioVisitor visitor) {
        visitor.visit(this);
    }
}

// Exportar para HTML
class HtmlExportVisitor implements RelatorioVisitor {
    @Override
    public void visit(RelatorioA ra) { System.out.println("Exportando " + ra.getDadosA() + " para <html>"); }
    @Override
    public void visit(RelatorioB rb) { System.out.println("Exportando " + rb.getDadosB() + " para <html>"); }
    @Override
    public void visit(RelatorioC rc) { System.out.println("Exportando " + rc.getDadosC() + " para <html>"); }
}

// Exportar para XLSX
class XlsxExportVisitor implements RelatorioVisitor {
    @Override
    public void visit(RelatorioA ra) { System.out.println("Exportando " + ra.getDadosA() + " para .xlsx"); }
    @Override
    public void visit(RelatorioB rb) { System.out.println("Exportando " + rb.getDadosB() + " para .xlsx"); }
    @Override
    public void visit(RelatorioC rc) { System.out.println("Exportando " + rc.getDadosC() + " para .xlsx"); }
}

// Exportar para PDF
class PdfExportVisitor implements RelatorioVisitor {
    @Override
    public void visit(RelatorioA ra) { System.out.println("Exportando " + ra.getDadosA() + " para .pdf"); }
    @Override
    public void visit(RelatorioB rb) { System.out.println("Exportando " + rb.getDadosB() + " para .pdf"); }
    @Override
    public void visit(RelatorioC rc) { System.out.println("Exportando " + rc.getDadosC() + " para .pdf"); }
}

public class main {
    public static void main(String[] args) {

        // Variando as listas para cada tipo de export à titulo de exemplo
        List<Relatorio> listaRelatoriosHTML = List.of(new RelatorioA(), new RelatorioB(), new RelatorioC());
        List<Relatorio> listaRelatoriosXLSX = List.of(new RelatorioB());
        List<Relatorio> listaRelatoriosPDF = List.of(new RelatorioB(), new RelatorioC());

        // Instanciando os visitors
        RelatorioVisitor exportadorHtml = new HtmlExportVisitor();
        RelatorioVisitor exportadorXlsx = new XlsxExportVisitor();
        RelatorioVisitor exportadorPdf = new PdfExportVisitor();

        // Executando os exports de cada lista
        System.out.println("--- Gerando HTML ---");
        for (Relatorio r : listaRelatoriosHTML) {
            r.accept(exportadorHtml);
        }

        System.out.println("\n--- Gerando XLSX ---");
        for (Relatorio r : listaRelatoriosXLSX) {
            r.accept(exportadorXlsx);
        }

        System.out.println("\n--- Gerando PDF ---");
        for (Relatorio r : listaRelatoriosPDF) {
            r.accept(exportadorPdf);
        }
    }
}
