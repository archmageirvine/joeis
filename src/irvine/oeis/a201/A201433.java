package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201433 Number of zero-sum -2..2 arrays of n elements with first through fourth differences also in -2..2.
 * @author Gregory Morse
 */
public class A201433 extends ArraySelector {

  /** Construct the sequence. */
  public A201433() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 2});
  }
}
