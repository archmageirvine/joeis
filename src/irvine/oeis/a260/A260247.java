package irvine.oeis.a260;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A260247 Number of (n+2)X(7+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000101 or 00001001.
 * @author Gregory Morse
 */
public class A260247 extends ArraySelector {

  /** Construct the sequence. */
  public A260247() {
    super(1, new LocalLineSumArray(1, 1, 1, "00000001 00000101 00001001"), 1, n -> new int[] {n + 2, 9});
  }
}
