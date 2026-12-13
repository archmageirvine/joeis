package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201437 Number of zero-sum -6..6 arrays of n elements with first through fourth differences also in -6..6.
 * @author Gregory Morse
 */
public class A201437 extends ArraySelector {

  /** Construct the sequence. */
  public A201437() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 6});
  }
}
