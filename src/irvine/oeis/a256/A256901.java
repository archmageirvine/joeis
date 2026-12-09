package irvine.oeis.a256;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A256901 Number of (n+2)X(5+2) 0..1 arrays with every 3X3 subblock sum of the two medians of the central row and column plus the two sums of the diagonal and antidiagonal nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A256901 extends ArraySelector {

  /** Construct the sequence. */
  public A256901() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 2, 6, 12, 16), 1, n -> new int[] {n + 2, 7});
  }
}
