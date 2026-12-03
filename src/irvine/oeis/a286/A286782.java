package irvine.oeis.a286;

/**
 * A286782 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section.
 * @author Gregory Morse
 */
public class A286782 extends DiagramTriangle {

  /** Construct the sequence. */
  public A286782() {
    super(n -> Math.max(n, 1), new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, Integer.MAX_VALUE, false)::vertex);
  }
}
