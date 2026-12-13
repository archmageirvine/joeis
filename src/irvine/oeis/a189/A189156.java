package irvine.oeis.a189;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189156 Number of nX4 binary arrays without the pattern 0 0 1 1 diagonally, vertically or horizontally.
 * @author Gregory Morse
 */
public class A189156 extends ArraySelector {

  /** Construct the sequence. */
  public A189156() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "0011",
      "0011",
      "0011",
      ""),
      1, 1, n -> new int[] {n, 4}, true);
  }
}
