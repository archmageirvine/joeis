package irvine.oeis.a208;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208038 Number of nX7 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208038 extends ArraySelector {

  /** Construct the sequence. */
  public A208038() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 010", "000 101"), 1, n -> new int[] {n, 7});
  }
}
