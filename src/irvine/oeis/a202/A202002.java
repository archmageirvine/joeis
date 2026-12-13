package irvine.oeis.a202;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202002
 * @author Gregory Morse
 */
public class A202002 extends ArraySelector {

  /** Construct the sequence. */
  public A202002() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 4});
  }
}
