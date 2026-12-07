package irvine.oeis.a260;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A260206 Number of (n+2)X(7+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000000 00000001 or 00010001.
 * @author Gregory Morse
 */
public class A260206 extends ArraySelector {

  /** Construct the sequence. */
  public A260206() {
    super(1, new LocalLineSumArray(1, 1, 1, "00000000 00000001 00010001"), 1, n -> new int[] {n + 2, 9});
  }
}
