package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250508 Number of (n+2)X(1+2) 0..2 arrays with nondecreasing maximum minus minimum of every three consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A250508 extends ArraySelector {

  /** Construct the sequence. */
  public A250508() {
    super(1, new FourCellPatternArray(1, 1, 1, 3,
      "0111 0121 0122 0211 0212 0221 0222 1000 1222 2000 2001 2010 "
        + "2011 2100 2101 2111",
      "0111 0121 0122 0211 0212 0221 0222 1000 1222 2000 2001 2010 "
        + "2011 2100 2101 2111",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 3}, true);
  }
}
