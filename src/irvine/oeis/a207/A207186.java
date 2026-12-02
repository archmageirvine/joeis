package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207186 Number of 7Xn 0..1 arrays avoiding 0 0 0 horizontally and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A207186 extends ArraySelector {

  /** Construct the sequence. */
  public A207186() {
    super(1, new BinaryPatternArray(1, 1, 1, "000", "010"), 1, n -> new int[] {7, n});
  }
}
