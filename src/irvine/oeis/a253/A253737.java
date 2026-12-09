package irvine.oeis.a253;

import irvine.oeis.UnequalCornerScoreArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A253737 Number of (n+2) X (5+2) 0..1 arrays with every 2 X 2 and 3 X 3 subblock diagonal sum minus antidiagonal sum unequal to its neighbors horizontally and vertically.
 * @author Gregory Morse
 */
public class A253737 extends ArraySelector {

  /** Construct the sequence. */
  public A253737() {
    super(1, new UnequalCornerScoreArray(1, 1, 1), 1, n -> new int[] {n + 2, 7});
  }
}
