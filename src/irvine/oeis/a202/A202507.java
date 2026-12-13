package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202507
 * @author Gregory Morse
 */
public class A202507 extends ArraySelector {

  /** Construct the sequence. */
  public A202507() {
    super(1, new BoundedDifferenceWords(3), 1, n -> new int[] {n, 4});
  }
}
