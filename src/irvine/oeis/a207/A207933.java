package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207933 Number of 7Xn 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 0 and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A207933 extends ArraySelector {

  /** Construct the sequence. */
  public A207933() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 010", "000 111"), 1, n -> new int[] {7, n});
  }
}
