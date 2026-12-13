package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201871 Number of zero-sum -6..6 arrays of n elements with first and second differences also in -6..6.
 * @author Gregory Morse
 */
public class A201871 extends ArraySelector {

  /** Construct the sequence. */
  public A201871() {
    super(1, new BoundedDifferenceWords(2), 1, n -> new int[] {n, 6});
  }
}
