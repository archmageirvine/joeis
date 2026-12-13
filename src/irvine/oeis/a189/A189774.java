package irvine.oeis.a189;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189774 Number of n X 4 binary arrays without the pattern 1 0 0 1 diagonally, vertically or horizontally.
 * @author Gregory Morse
 */
public class A189774 extends ArraySelector {

  /** Construct the sequence. */
  public A189774() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "1001",
      "1001",
      "1001",
      ""),
      1, 1, n -> new int[] {n, 4}, true);
  }
}
