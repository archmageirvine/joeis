package irvine.oeis.a208;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208043 Number of 7Xn 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208043 extends ArraySelector {

  /** Construct the sequence. */
  public A208043() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 010", "000 101"), 1, n -> new int[] {7, n});
  }
}
