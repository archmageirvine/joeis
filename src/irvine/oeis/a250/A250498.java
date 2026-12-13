package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250498
 * @author Gregory Morse
 */
public class A250498 extends ArraySelector {

  /** Construct the sequence. */
  public A250498() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "1010 1100",
      "1010 1100",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 4}, true);
  }
}
