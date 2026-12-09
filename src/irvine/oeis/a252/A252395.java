package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252395 Number of (n+2)X(4+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum less than 4.
 * @author Gregory Morse
 */
public class A252395 extends ArraySelector {

  /** Construct the sequence. */
  public A252395() {
    super(1, new LocalLineSumArray(1, 1, 1, 3, 0b1111, 0b1111, 0b1111, 0b1111), 1, n -> new int[] {n + 2, 6});
  }
}
