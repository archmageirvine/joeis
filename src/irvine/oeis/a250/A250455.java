package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250455
 * @author Gregory Morse
 */
public class A250455 extends ArraySelector {

  /** Construct the sequence. */
  public A250455() {
    super(1, new FourCellPatternArray(1, 1, 1, 3,
      "1000 2000 2001 2010 2011 2100 2101 2110 2111",
      "1000 2000 2001 2010 2011 2100 2101 2110 2111",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 3}, true);
  }
}
