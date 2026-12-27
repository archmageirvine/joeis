package irvine.oeis.a398;

import irvine.oeis.cons.EulerAlternatingSum;

/**
 * A398362 Decimal expansion of Sum_{k&gt;=0} (-1)^k * H(2*k+1,2) / (2*k+1)^2, where H(k,2) = A007406(k)/A007407(k) is the k-th generalized harmonic number of order 2.
 * @author Gregory Morse
 */
public class A398362 extends EulerAlternatingSum {

  /** Construct the sequence. */
  public A398362() {
    super(0, 0, 2, (k, h) -> h.apply(2 * k + 1).divide(2 * k + 1).divide(2 * k + 1));
  }
}
