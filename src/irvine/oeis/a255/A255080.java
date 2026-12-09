package irvine.oeis.a255;

import irvine.oeis.DiagonalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A255080 Number of (n+2)X(6+2) 0..1 arrays with no 3x3 subblock diagonal sum one and no antidiagonal sum one.
 * @author Gregory Morse
 */
public class A255080 extends ArraySelector {

  /** Construct the sequence. */
  public A255080() {
    super(1, new DiagonalLineSumArray(1, 1, 1, 0b1101, 0b1101), 1, n -> new int[] {n + 2, 8});
  }
}
