package irvine.oeis.a392;

import irvine.oeis.PrimeIndexRows;

/**
 * A392374 Irregular triangle read by rows where row n lists the 0-based partial alternating sums of the prime indices of n.
 * @author Gregory Morse
 */
public class A392374 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A392374() {
    super(1, p -> alternating(reverse(p), false));
  }
}
