package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207004 Number of 7Xn 0..1 arrays avoiding 0 1 0 horizontally and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A207004 extends ArraySelector {

  /** Construct the sequence. */
  public A207004() {
    super(1, new BinaryPatternArray(1, 1, 1, "010", "011"), 1, n -> new int[] {7, n});
  }
}
