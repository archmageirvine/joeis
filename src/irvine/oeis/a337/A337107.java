package irvine.oeis.a337;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A337107 Irregular triangle read by rows where T(n,k) is the number of strict length-k chains of divisors from n! to 1.
 * @author Gregory Morse
 */
public class A337107 extends DivisorChainRows {

  /** Construct the sequence. */
  public A337107() {
    super(1, n -> chains(n, Chain.ENDPOINTS));
  }
}
