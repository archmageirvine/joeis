package irvine.oeis.a202;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202000
 * @author Gregory Morse
 */
public class A202000 extends ArraySelector {

  /** Construct the sequence. */
  public A202000() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 2});
  }
}
