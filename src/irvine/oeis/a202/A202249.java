package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202249
 * @author Gregory Morse
 */
public class A202249 extends ArraySelector {

  /** Construct the sequence. */
  public A202249() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {n, 5});
  }
}
