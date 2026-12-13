package irvine.oeis.a189;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189906 Number of 4Xn binary arrays without the pattern 0 0 1 1 diagonally, vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189906 extends ArraySelector {

  /** Construct the sequence. */
  public A189906() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "0011",
      "0011",
      "0011",
      "0011"),
      1, 1, n -> new int[] {4, n}, true);
  }
}
