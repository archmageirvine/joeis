package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252323
 * @author Gregory Morse
 */
public class A252323 extends ArraySelector {

  /** Construct the sequence. */
  public A252323() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x3b7, 0x3b7, 0x3b7, 0x3b7), 3, 3, n -> new int[] {n + 2, 4}, true);
  }
}
