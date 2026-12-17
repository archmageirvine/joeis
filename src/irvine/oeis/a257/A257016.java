package irvine.oeis.a257;

import irvine.oeis.array.SpacedDiagonalSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257016 Number of (n+2)X(3+2) 0..2 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum.
 * @author Gregory Morse
 */
public class A257016 extends ArraySelector {

  /** Construct the sequence. */
  public A257016() {
    super(1, new SpacedDiagonalSums(3, true), 1, n -> new int[] {n, 3});
  }
}
