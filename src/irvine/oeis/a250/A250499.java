package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250499 Number of (n+2)X(3+2) 0..1 arrays with nondecreasing medians of every three consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A250499 extends ArraySelector {

  /** Construct the sequence. */
  public A250499() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "1010 1100",
      "1010 1100",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 5}, true);
  }
}
