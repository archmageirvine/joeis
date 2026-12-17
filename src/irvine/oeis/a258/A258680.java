package irvine.oeis.a258;

import irvine.oeis.array.SpacedDiagonalSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A258680 Number of (n+2)X(7+2) 0..1 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum.
 * @author Gregory Morse
 */
public class A258680 extends ArraySelector {

  /** Construct the sequence. */
  public A258680() {
    super(1, new SpacedDiagonalSums(2, true), 1, n -> new int[] {n, 7});
  }
}
