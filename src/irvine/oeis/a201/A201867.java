package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201867 Number of zero-sum -2..2 arrays of n elements with first and second differences also in -2..2.
 * @author Gregory Morse
 */
public class A201867 extends ArraySelector {

  /** Construct the sequence. */
  public A201867() {
    super(1, new BoundedDifferenceWords(2), 1, n -> new int[] {n, 2});
  }
}
