package irvine.oeis.a189;

import irvine.oeis.FourCellPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189155
 * @author Gregory Morse
 */
public class A189155 extends ArraySelector {

  /** Construct the sequence. */
  public A189155() {
    super(1, new FourCellPatternArray(1, 1, 1, 2,
      "0011",
      "0011",
      "0011",
      ""),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
