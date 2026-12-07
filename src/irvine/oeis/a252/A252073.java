package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252073 Number of (n+2)X(6+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 0 3 or 4.
 * @author Gregory Morse
 */
public class A252073 extends ArraySelector {

  /** Construct the sequence. */
  public A252073() {
    super(1, new LocalLineSumArray(1, 1, 1, 3, 0b1100110, 0b1100110, 0b1100110, 0b1100110), 1, n -> new int[] {n + 2, 8});
  }
}
