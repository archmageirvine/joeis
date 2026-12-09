package irvine.oeis.a256;

import irvine.oeis.DiagonalLineSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A256733 Number of (n+2)X(6+2) 0..1 arrays with no 3x3 subblock diagonal sum zero and no antidiagonal sum three.
 * @author Gregory Morse
 */
public class A256733 extends ArraySelector {

  /** Construct the sequence. */
  public A256733() {
    super(1, new DiagonalLineSumArray(1, 1, 1, 0b1110, 0b111), 1, n -> new int[] {n + 2, 8});
  }
}
