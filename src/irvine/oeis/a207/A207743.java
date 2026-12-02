package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207743 Number of 5Xn 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207743 extends ArraySelector {

  /** Construct the sequence. */
  public A207743() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 010", "001 100"), 1, n -> new int[] {5, n});
  }
}
