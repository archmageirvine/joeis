package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250568
 * @author Gregory Morse
 */
public class A250568 extends ArraySelector {

  /** Construct the sequence. */
  public A250568() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "1000",
      "1000",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 4}, true);
  }
}
