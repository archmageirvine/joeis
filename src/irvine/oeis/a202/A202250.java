package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202250 Number of zero-sum -6..6 arrays of n elements with adjacent element differences also in -6..6.
 * @author Gregory Morse
 */
public class A202250 extends ArraySelector {

  /** Construct the sequence. */
  public A202250() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {n, 6});
  }
}
