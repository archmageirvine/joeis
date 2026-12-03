package irvine.oeis.a286;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A286796 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section.
 * @author Gregory Morse
 */
public class A286796 extends LambdaTriangle {

  /** Construct the sequence. */
  public A286796() {
    super(0, new LoopDiagramSeries(LoopDiagramSeries.Equation.SKELETON_VERTEX, Integer.MAX_VALUE, false)::derivedCoefficient);
  }
}
