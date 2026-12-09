package irvine.oeis.a254;

import irvine.oeis.DiagonalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A254846 Number of (n+2)X(n+2) 0..1 arrays with no 3x3 subblock diagonal sum one and no antidiagonal sum two.
 * @author Gregory Morse
 */
public class A254846 extends ArraySelector {

  /** Construct the sequence. */
  public A254846() {
    super(1, new DiagonalLineSumArray(1, 1, 1, 0b1101, 0b1011), 1, n -> new int[] {n + 2, n + 2});
  }
}
