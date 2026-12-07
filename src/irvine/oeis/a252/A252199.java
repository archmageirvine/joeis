package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252199 Number of (n+2)X(6+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 3 5 6 or 7.
 * @author Gregory Morse
 */
public class A252199 extends ArraySelector {

  /** Construct the sequence. */
  public A252199() {
    super(1, new LocalLineSumArray(1, 1, 1, 4, 0b1100010110, 0b1100010110, 0b1100010110, 0b1100010110), 1, n -> new int[] {n + 2, 8});
  }
}
