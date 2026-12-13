package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202509
 * @author Gregory Morse
 */
public class A202509 extends ArraySelector {

  /** Construct the sequence. */
  public A202509() {
    super(1, new BoundedDifferenceWords(3), 1, n -> new int[] {n, 6});
  }
}
