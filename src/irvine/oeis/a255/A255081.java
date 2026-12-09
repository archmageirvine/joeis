package irvine.oeis.a255;

import irvine.oeis.DiagonalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A255081 Number of (n+2)X(7+2) 0..1 arrays with no 3x3 subblock diagonal sum one and no antidiagonal sum one.
 * @author Gregory Morse
 */
public class A255081 extends ArraySelector {

  /** Construct the sequence. */
  public A255081() {
    super(1, new DiagonalLineSumArray(1, 1, 1, 0b1101, 0b1101), 1, n -> new int[] {n + 2, 9});
  }
}
