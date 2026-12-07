package irvine.oeis.a208;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208500 Number of nX7 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 1 0 and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A208500 extends ArraySelector {

  /** Construct the sequence. */
  public A208500() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 001", "010 111"), 1, n -> new int[] {n, 7});
  }
}
