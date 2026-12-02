package irvine.oeis.a208;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208168 Number of 7Xn 0..1 arrays avoiding 0 0 0 and 1 0 1 horizontally and 0 0 1 and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A208168 extends ArraySelector {

  /** Construct the sequence. */
  public A208168() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 101", "001 010"), 1, n -> new int[] {7, n});
  }
}
