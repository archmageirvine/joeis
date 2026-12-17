package irvine.oeis.a390;

import irvine.oeis.PrimeIndexRows;

/**
 * A390307 Irregular triangle read by rows where row n lists the first sums of prime indices of n.
 * @author Gregory Morse
 */
public class A390307 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A390307() {
    super(4, p -> sums(reverse(p), false));
  }
}
