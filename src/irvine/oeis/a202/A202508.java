package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202508
 * @author Gregory Morse
 */
public class A202508 extends ArraySelector {

  /** Construct the sequence. */
  public A202508() {
    super(1, new BoundedDifferenceWords(3), 1, n -> new int[] {n, 5});
  }
}
