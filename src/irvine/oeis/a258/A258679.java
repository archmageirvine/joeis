package irvine.oeis.a258;

import irvine.oeis.array.SpacedDiagonalSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A258679 Number of (n+2)X(6+2) 0..1 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum.
 * @author Gregory Morse
 */
public class A258679 extends ArraySelector {

  /** Construct the sequence. */
  public A258679() {
    super(1, new SpacedDiagonalSums(2, true), 1, n -> new int[] {n, 6});
  }
}
