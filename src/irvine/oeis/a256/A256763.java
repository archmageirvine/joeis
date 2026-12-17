package irvine.oeis.a256;

import irvine.oeis.array.SpacedDiagonalSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A256763 Number of (n+2)X(n+2) 0..1 arrays with no 3x3 subblock diagonal sum less than the antidiagonal sum.
 * @author Gregory Morse
 */
public class A256763 extends ArraySelector {

  /** Construct the sequence. */
  public A256763() {
    super(1, new SpacedDiagonalSums(2, false), 1, n -> new int[] {n, n});
  }
}
