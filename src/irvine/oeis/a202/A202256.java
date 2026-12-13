package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202256 Number of zero-sum -n..n arrays of 6 elements with adjacent element differences also in -n..n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202256 extends ArraySelector {

  /** Construct the sequence. */
  public A202256() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {6, n});
  }
}
