package irvine.oeis.a208;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208696 Number of nX6 0..1 arrays avoiding 0 0 1 and 1 0 0 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208696 extends ArraySelector {

  /** Construct the sequence. */
  public A208696() {
    super(1, new BinaryPatternArray(1, 1, 1, "001 100", "010 101"), 1, n -> new int[] {n, 6});
  }
}
