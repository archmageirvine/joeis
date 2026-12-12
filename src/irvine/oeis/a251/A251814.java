package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251814
 * @author Gregory Morse
 */
public class A251814 extends ArraySelector {

  /** Construct the sequence. */
  public A251814() {
    super(1, new LocalLineSumArray(1, 3, 3, 3, 0x2c, 0x2c, 0x2c, 0x2c), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
