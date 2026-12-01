package irvine.oeis.a229;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A229131 Numbers k such that the distance between the k-th triangular number and the nearest square is exactly 1.
 * O.g.f.: x*(-x^7 + 2*x^6 - 2*x^5 + 4*x^4 - 5*x^3 + 2*x^2 + x + 1)/((1-6*x^3+x^6)*(1-x)).
 * @author Gregory Morse
 */
public class A229131 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A229131() {
    super(1, new long[] {0, 1, 1, 2, -5, 4, -2, 2, -1}, new long[] {1, -1, 0, -6, 6, 0, 1, -1});
  }
}
