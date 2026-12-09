package irvine.oeis.a251;

import irvine.oeis.BalancedBlockSupportArray;

/**
 * A251236 T(n,k) = Number of (n+1) X (k+1) 0..3 arrays with every 2 X 2 subblock summing to 6 and no 2 X 2 subblock having exactly two nonzero entries.
 * having exactly two nonzero entries.
 * @author Gregory Morse
 */
public class A251236 extends BalancedBlockSupportArray {

  /** Construct the sequence. */
  public A251236() {
    super(3);
  }
}
