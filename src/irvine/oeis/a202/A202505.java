package irvine.oeis.a202;

import irvine.oeis.BoundedDifferenceWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202505
 * @author Gregory Morse
 */
public class A202505 extends ArraySelector {

  /** Construct the sequence. */
  public A202505() {
    super(1, new BoundedDifferenceWords(3), 1, n -> new int[] {n, 2});
  }
}
