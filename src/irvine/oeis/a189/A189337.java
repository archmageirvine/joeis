package irvine.oeis.a189;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189337
 * @author Gregory Morse
 */
public class A189337 extends ArraySelector {

  /** Construct the sequence. */
  public A189337() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "1001",
      "1001",
      "1001",
      "1001"),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
