package irvine.oeis.a286;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A286781 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section.
 * @author Gregory Morse
 */
public class A286781 extends LambdaTriangle {

  /** Construct the sequence. */
  public A286781() {
    super(0, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, Integer.MAX_VALUE, false)::coefficient);
  }
}
