package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252497 Number of (n+2)X(1+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum less than 5.
 * @author Gregory Morse
 */
public class A252497 extends ArraySelector {

  /** Construct the sequence. */
  public A252497() {
    super(1, new LocalLineSumArray(1, 1, 1, 4, 0b11111, 0b11111, 0b11111, 0b11111), 1, n -> new int[] {n + 2, 3});
  }
}
