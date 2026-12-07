package irvine.oeis.a286;

/**
 * A286798 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section. .
 * @author Gregory Morse
 */
public class A286798 extends DiagramTriangle {

  /** Construct the sequence. */
  public A286798() {
    super(n -> Math.max(1, (int) ((2L * n + 2) / 3)), new LoopDiagramSeries(LoopDiagramSeries.Equation.UNSCREENED_VERTEX, Integer.MAX_VALUE, false)::coefficient);
  }
}
