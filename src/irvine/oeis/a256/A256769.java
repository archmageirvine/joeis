package irvine.oeis.a256;

import irvine.oeis.array.SpacedDiagonalSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A256769 Number of (n+2)X(6+2) 0..1 arrays with no 3x3 subblock diagonal sum less than the antidiagonal sum.
 * @author Gregory Morse
 */
public class A256769 extends ArraySelector {

  /** Construct the sequence. */
  public A256769() {
    super(1, new SpacedDiagonalSums(2, false), 1, n -> new int[] {n, 6});
  }
}
