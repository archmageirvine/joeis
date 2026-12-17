package irvine.oeis.a391;

import irvine.oeis.PrimeIndexRows;

/**
 * A391982 Irregular triangle read by rows where row n lists the trimmed zero-based partial alternating sums of the reversed prime indices of n.
 * @author Gregory Morse
 */
public class A391982 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A391982() {
    super(2, p -> alternating(p, true));
  }
}
