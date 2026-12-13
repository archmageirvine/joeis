package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201870 Number of zero-sum -5..5 arrays of n elements with first and second differences also in -5..5.
 * @author Gregory Morse
 */
public class A201870 extends ArraySelector {

  /** Construct the sequence. */
  public A201870() {
    super(1, new BoundedDifferenceWords(2), 1, n -> new int[] {n, 5});
  }
}
