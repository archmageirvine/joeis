package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252587
 * @author Gregory Morse
 */
public class A252587 extends ArraySelector {

  /** Construct the sequence. */
  public A252587() {
    super(1, new LocalLineSumArray(1, 3, 3, 4, 0x78, 0x78, 0x78, 0x78), 3, 3, n -> new int[] {n + 2, 3}, true);
  }
}
