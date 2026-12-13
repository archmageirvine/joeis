package irvine.oeis.a189;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189336 Number of nX2 binary arrays without the pattern 1 0 0 1 diagonally, vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189336 extends ArraySelector {

  /** Construct the sequence. */
  public A189336() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "1001",
      "1001",
      "1001",
      "1001"),
      1, 1, n -> new int[] {n, 2}, true);
  }
}
