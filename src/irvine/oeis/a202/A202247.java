package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202247 Number of zero-sum -3..3 arrays of n elements with adjacent element differences also in -3..3.
 * @author Gregory Morse
 */
public class A202247 extends ArraySelector {

  /** Construct the sequence. */
  public A202247() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {n, 3});
  }
}
