package irvine.oeis.a097;

import irvine.oeis.triangle.EvaluatedSeriesTriangle;

/**
 * A097186 Triangle read by rows in which row n gives coefficients of polynomial R_n(y) that satisfies R_n(1/3) = 3^n, where R_n(y) forms the initial (n+1) terms of g.f. A057083(y)^(n+1).
 * @author Gregory Morse
 */
public class A097186 extends EvaluatedSeriesTriangle {

  /** Construct the sequence. */
  public A097186() {
    super(3, 3);
  }
}
