package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202248 Number of zero-sum -4..4 arrays of n elements with adjacent element differences also in -4..4.
 * @author Gregory Morse
 */
public class A202248 extends ArraySelector {

  /** Construct the sequence. */
  public A202248() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {n, 4});
  }
}
