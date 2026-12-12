package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250497
 * @author Gregory Morse
 */
public class A250497 extends ArraySelector {

  /** Construct the sequence. */
  public A250497() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "1010 1100",
      "1010 1100",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 3}, true);
  }
}
