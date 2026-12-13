package irvine.oeis.a251;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251814 Number of (n+2)X(3+2) 0..2 arrays with every row, column, diagonal or antidiagonal in each 3X3 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251814 extends ArraySelector {

  /** Construct the sequence. */
  public A251814() {
    super(1, new LocalLineSumArray(1, 3, 3, 3, 0x2c, 0x2c, 0x2c, 0x2c), 3, 3, n -> new int[] {n + 2, 5}, true);
  }
}
