package irvine.oeis.a252;

import irvine.oeis.LocalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A252160 Number of (n+2)X(1+2) 0..3 arrays with every 3X3 subblock row and column sum equal to 2 3 4 6 or 7 and every 3X3 diagonal and antidiagonal sum not equal to 2 3 4 6 or 7.
 * @author Gregory Morse
 */
public class A252160 extends ArraySelector {

  /** Construct the sequence. */
  public A252160() {
    super(1, new LocalLineSumArray(1, 1, 1, 4, 0b11011100, 0b11011100, 0b1100100011, 0b1100100011), 1, n -> new int[] {n + 2, 3});
  }
}
