package irvine.oeis.a202;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202004
 * @author Gregory Morse
 */
public class A202004 extends ArraySelector {

  /** Construct the sequence. */
  public A202004() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 6});
  }
}
