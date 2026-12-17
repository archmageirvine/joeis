package irvine.oeis.a390;

import irvine.oeis.PrimeIndexRows;

/**
 * A390362 Irregular triangle read by rows where row n lists the first sums of reversed prime indices of n.
 * @author Gregory Morse
 */
public class A390362 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A390362() {
    super(4, p -> sums(p, false));
  }
}
