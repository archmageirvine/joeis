package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202507 Number of zero-sum -4..4 arrays of n elements with first through third differences also in -4..4.
 * @author Gregory Morse
 */
public class A202507 extends ArraySelector {

  /** Construct the sequence. */
  public A202507() {
    super(1, new BoundedDifferenceWords(3), 1, n -> new int[] {n, 4});
  }
}
