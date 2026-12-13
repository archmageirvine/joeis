package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250824 Number of (n+2)X(5+2) 0..1 arrays with nondecreasing maximum minus minimum of every three consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A250824 extends ArraySelector {

  /** Construct the sequence. */
  public A250824() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "0111 1000",
      "0111 1000",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 7}, true);
  }
}
