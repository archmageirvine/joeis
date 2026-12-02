package irvine.oeis.a259;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A259951 Number of (n+2) X (7+2) 0..1 arrays with each 3 X 3 subblock having clockwise perimeter pattern 00000000 00000001 or 00000101.
 * @author Gregory Morse
 */
public class A259951 extends ArraySelector {

  /** Construct the sequence. */
  public A259951() {
    super(1, new LocalLineSumArray(1, 1, 1, "00000000 00000001 00000101"), 1, n -> new int[] {n + 2, 9});
  }
}
