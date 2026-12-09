package irvine.oeis.a253;

import irvine.oeis.MonotoneThreeByThreeScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253818 Number of (n+2)X(6+2) 0..1 arrays with every 3X3 subblock diagonal sum minus antidiagonal median nondecreasing horizontally and vertically.
 * @author Gregory Morse
 */
public class A253818 extends ArraySelector {

  /** Construct the sequence. */
  public A253818() {
    super(1, new MonotoneThreeByThreeScoreArray(1, 1, 1, 2, false, 12, -14), 1, n -> new int[] {n + 2, 8});
  }
}
