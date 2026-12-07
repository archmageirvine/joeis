package irvine.oeis.a259;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A259960 Number of (n+2)X(6+2) 0..1 arrays with each 3X3 subblock having clockwise perimeter pattern 00000000 00000001 or 00001001.
 * @author Gregory Morse
 */
public class A259960 extends ArraySelector {

  /** Construct the sequence. */
  public A259960() {
    super(1, new LocalLineSumArray(1, 1, 1, "00000000 00000001 00001001"), 1, n -> new int[] {n + 2, 8});
  }
}
