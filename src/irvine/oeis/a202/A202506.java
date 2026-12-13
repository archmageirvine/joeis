package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202506 Number of zero-sum -3..3 arrays of n elements with first through third differences also in -3..3.
 * @author Gregory Morse
 */
public class A202506 extends ArraySelector {

  /** Construct the sequence. */
  public A202506() {
    super(1, new BoundedDifferenceWords(3), 1, n -> new int[] {n, 3});
  }
}
