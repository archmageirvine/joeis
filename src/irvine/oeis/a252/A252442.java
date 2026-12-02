package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252442 Number of (n+2)X(2+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum less than 3.
 * @author Gregory Morse
 */
public class A252442 extends ArraySelector {

  /** Construct the sequence. */
  public A252442() {
    super(1, new LocalLineSumArray(1, 1, 1, 3, 0b111, 0b111, 0b111, 0b111), 1, n -> new int[] {n + 2, 4});
  }
}
