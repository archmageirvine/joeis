package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202510 Number of zero-sum -7..7 arrays of n elements with first through third differences also in -7..7.
 * @author Gregory Morse
 */
public class A202510 extends ArraySelector {

  /** Construct the sequence. */
  public A202510() {
    super(1, new BoundedDifferenceWords(3), 1, n -> new int[] {n, 7});
  }
}
