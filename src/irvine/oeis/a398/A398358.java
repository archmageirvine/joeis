package irvine.oeis.a398;

import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A398358 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(k,2) / (2*k+1), where H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398358 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A398358() {
    super(0, 1, 2, (k, h) -> h.apply(k).divide(2 * k + 1));
  }
}
