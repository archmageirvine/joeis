package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252119 Number of (n+2)X(2+2) 0..3 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum less than 6.
 * @author Gregory Morse
 */
public class A252119 extends ArraySelector {

  /** Construct the sequence. */
  public A252119() {
    super(1, new LocalLineSumArray(1, 1, 1, 4, 0b111111, 0b111111, 0b111111, 0b111111), 1, n -> new int[] {n + 2, 4});
  }
}
