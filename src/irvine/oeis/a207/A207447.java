package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207447 Number of 7Xn 0..1 arrays avoiding 0 0 1 and 0 1 0 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207447 extends ArraySelector {

  /** Construct the sequence. */
  public A207447() {
    super(1, new BinaryPatternArray(1, 1, 1, "001 010", "001 100"), 1, n -> new int[] {7, n});
  }
}
