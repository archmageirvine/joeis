package irvine.oeis.a201;

import irvine.oeis.CircularZeroProductWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A201999
 * @author Gregory Morse
 */
public class A201999 extends ArraySelector {

  /** Construct the sequence. */
  public A201999() {
    super(1, new CircularZeroProductWords(), 1, n -> new int[] {n, 1});
  }
}
