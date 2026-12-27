package irvine.oeis.a337;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A337255 Irregular triangle read by rows where T(n,k) is the number of strict length-k chains of divisors starting with n.
 * @author Gregory Morse
 */
public class A337255 extends DivisorChainRows {

  /** Construct the sequence. */
  public A337255() {
    super(1, n -> chains(n, Chain.START));
  }
}
