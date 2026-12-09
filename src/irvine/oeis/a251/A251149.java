package irvine.oeis.a251;

import irvine.oeis.BalancedBlockSupportArray;

/**
 * A251149 T(n,k) = Number of (n+1) X (k+1) 0..2 arrays with every 2 X 2 subblock summing to 4 and no 2 X 2 subblock having exactly two nonzero entries.
 * having exactly two nonzero entries.
 * @author Gregory Morse
 */
public class A251149 extends BalancedBlockSupportArray {

  /** Construct the sequence. */
  public A251149() {
    super(2);
  }
}
