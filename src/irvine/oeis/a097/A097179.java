package irvine.oeis.a097;

import irvine.oeis.triangle.EvaluatedSeriesTriangle;

/**
 * A097179 Triangle read by rows in which row n gives coefficients of polynomial R_n(y) that satisfies R_n(1/2) = 4^n, where R_n(y) forms the initial (n+1) terms of g.f. A077860(y)^(n+1).
 * @author Gregory Morse
 */
public class A097179 extends EvaluatedSeriesTriangle {

  /** Construct the sequence. */
  public A097179() {
    super(4, 2);
  }
}
