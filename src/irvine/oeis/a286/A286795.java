package irvine.oeis.a286;

/**
 * A286795 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section.
 * @author Gregory Morse
 */
public class A286795 extends DiagramTriangle {

  /** Construct the sequence. */
  public A286795() {
    super(n -> Math.max(n, 1), new LoopDiagramSeries(LoopDiagramSeries.Equation.SKELETON_VERTEX, Integer.MAX_VALUE, false)::coefficient);
  }
}
