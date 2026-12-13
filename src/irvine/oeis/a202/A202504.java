package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202504 Number of zero-sum -1..1 arrays of n elements with first through third differences also in -1..1.
 * @author Gregory Morse
 */
public class A202504 extends ArraySelector {

  /** Construct the sequence. */
  public A202504() {
    super(1, new BoundedDifferenceWords(3), 1, n -> new int[] {n, 1});
  }
}
