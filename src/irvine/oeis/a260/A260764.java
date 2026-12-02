package irvine.oeis.a260;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A260764 Number of (n+2)X(5+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000001 00000011 or 00010011.
 * @author Gregory Morse
 */
public class A260764 extends ArraySelector {

  /** Construct the sequence. */
  public A260764() {
    super(1, new LocalLineSumArray(1, 1, 1, "00000001 00000011 00010011"), 1, n -> new int[] {n + 2, 7});
  }
}
