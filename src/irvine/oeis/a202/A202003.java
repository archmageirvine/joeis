package irvine.oeis.a202;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202003
 * @author Gregory Morse
 */
public class A202003 extends ArraySelector {

  /** Construct the sequence. */
  public A202003() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 5});
  }
}
