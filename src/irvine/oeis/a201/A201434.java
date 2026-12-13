package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201434 Number of zero-sum -3..3 arrays of n elements with first through fourth differences also in -3..3.
 * @author Gregory Morse
 */
public class A201434 extends ArraySelector {

  /** Construct the sequence. */
  public A201434() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 3});
  }
}
