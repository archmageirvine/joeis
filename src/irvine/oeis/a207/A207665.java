package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207665 Number of 7Xn 0..1 arrays avoiding 0 0 0 and 1 1 1 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207665 extends ArraySelector {

  /** Construct the sequence. */
  public A207665() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 111", "001 100"), 1, n -> new int[] {7, n});
  }
}
