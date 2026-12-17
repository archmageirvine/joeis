package irvine.oeis.a391;

import irvine.oeis.PrimeIndexRows;

/**
 * A391981 Irregular triangle read by rows where row n lists the trimmed zero-based partial alternating sums of the prime indices of n.
 * @author Gregory Morse
 */
public class A391981 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A391981() {
    super(2, p -> alternating(reverse(p), true));
  }
}
