package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202251
 * @author Gregory Morse
 */
public class A202251 extends ArraySelector {

  /** Construct the sequence. */
  public A202251() {
    super(1, new BoundedDifferenceWords(1), 1, n -> new int[] {n, 7});
  }
}
