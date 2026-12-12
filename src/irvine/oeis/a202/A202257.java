package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202257
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A202257 extends ArraySelector {

  /** Construct the sequence. */
  public A202257() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {7, n});
  }
}
