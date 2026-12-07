package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252444 Number of (n+2)X(4+2) 0..2 arrays with every 3X3 subblock row, column, diagonal and antidiagonal sum less than 3.
 * @author Gregory Morse
 */
public class A252444 extends ArraySelector {

  /** Construct the sequence. */
  public A252444() {
    super(1, new LocalLineSumArray(1, 1, 1, 3, 0b111, 0b111, 0b111, 0b111), 1, n -> new int[] {n + 2, 6});
  }
}
