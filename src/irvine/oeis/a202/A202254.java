package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202254 Number of zero-sum -n..n arrays of 4 elements with adjacent element differences also in -n..n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202254 extends ArraySelector {

  /** Construct the sequence. */
  public A202254() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {4, n});
  }
}
