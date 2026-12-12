package irvine.oeis.a189;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189338
 * @author Gregory Morse
 */
public class A189338 extends ArraySelector {

  /** Construct the sequence. */
  public A189338() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "1001",
      "1001",
      "1001",
      "1001"),
      1, 1, n -> new int[] {n, 4}, true);
  }
}
