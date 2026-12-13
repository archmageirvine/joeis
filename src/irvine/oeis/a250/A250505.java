package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250505
 * @author Gregory Morse
 */
public class A250505 extends ArraySelector {

  /** Construct the sequence. */
  public A250505() {
    super(1, new FourCellPatternArray(1, 1, 1, 3,
      "1010 1020 1100 1200 2010 2020 2021 2100 2120 2121 2200 2201 "
        + "2210 2211",
      "1010 1020 1100 1200 2010 2020 2021 2100 2120 2121 2200 2201 "
        + "2210 2211",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 3}, true);
  }
}
