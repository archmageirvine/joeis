package irvine.oeis.a250;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250822
 * @author Gregory Morse
 */
public class A250822 extends ArraySelector {

  /** Construct the sequence. */
  public A250822() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "0111 1000",
      "0111 1000",
      "",
      ""),
      1, 1, n -> new int[] {n + 2, 5}, true);
  }
}
