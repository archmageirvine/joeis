package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207092 Number of 6Xn 0..1 arrays avoiding 0 0 0 horizontally and 0 0 1 vertically.
 * @author Gregory Morse
 */
public class A207092 extends ArraySelector {

  /** Construct the sequence. */
  public A207092() {
    super(1, new BinaryPatternArray(1, 1, 1, "000", "001"), 1, n -> new int[] {6, n});
  }
}
