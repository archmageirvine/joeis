package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252602 Number of (n+2)X(5+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum not equal to 1 2 or 5.
 * @author Gregory Morse
 */
public class A252602 extends ArraySelector {

  /** Construct the sequence. */
  public A252602() {
    super(1, new LocalLineSumArray(1, 1, 1, 3, 0b1011001, 0b1011001, 0b1011001, 0b1011001), 1, n -> new int[] {n + 2, 7});
  }
}
