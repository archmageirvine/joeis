package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202255 Number of zero-sum -n..n arrays of 5 elements with adjacent element differences also in -n..n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202255 extends ArraySelector {

  /** Construct the sequence. */
  public A202255() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {5, n});
  }
}
