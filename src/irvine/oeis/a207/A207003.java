package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207003 Number of 6Xn 0..1 arrays avoiding 0 1 0 horizontally and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A207003 extends ArraySelector {

  /** Construct the sequence. */
  public A207003() {
    super(1, new BinaryPatternArray(1, 1, 1, "010", "011"), 1, n -> new int[] {6, n});
  }
}
