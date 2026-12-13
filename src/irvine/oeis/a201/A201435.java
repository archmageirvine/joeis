package irvine.oeis.a201;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201435 Number of zero-sum -4..4 arrays of n elements with first through fourth differences also in -4..4.
 * @author Gregory Morse
 */
public class A201435 extends ArraySelector {

  /** Construct the sequence. */
  public A201435() {
    super(1, new BoundedDifferenceWords(4), 1, n -> new int[] {n, 4});
  }
}
