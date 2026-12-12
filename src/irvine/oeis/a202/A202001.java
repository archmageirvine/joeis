package irvine.oeis.a202;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202001
 * @author Gregory Morse
 */
public class A202001 extends ArraySelector {

  /** Construct the sequence. */
  public A202001() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 3});
  }
}
