package irvine.oeis.a390;

import irvine.oeis.PrimeIndexRows;

/**
 * A390308 Irregular triangle read by rows where row n lists the first sums minus 1 of the 1-prepended prime indices of n.
 * @author Gregory Morse
 */
public class A390308 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A390308() {
    super(2, p -> sums(reverse(p), true));
  }
}
