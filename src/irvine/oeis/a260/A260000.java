package irvine.oeis.a260;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A260000 Number of (n+2)X(7+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000011 or 00000101.
 * @author Gregory Morse
 */
public class A260000 extends ArraySelector {

  /** Construct the sequence. */
  public A260000() {
    super(1, new LocalLineSumArray(1, 1, 1, "00000001 00000011 00000101"), 1, n -> new int[] {n + 2, 9});
  }
}
