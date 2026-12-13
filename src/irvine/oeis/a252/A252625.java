package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252625
 * @author Gregory Morse
 */
public class A252625 extends ArraySelector {

  /** Construct the sequence. */
  public A252625() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x2b5, 0x2b5, 0x2b5, 0x2b5), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
