package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207687 Number of 7Xn 0..1 arrays avoiding 0 0 0 and 1 0 1 horizontally and 0 0 1 and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A207687 extends ArraySelector {

  /** Construct the sequence. */
  public A207687() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 101", "001 111"), 1, n -> new int[] {7, n});
  }
}
