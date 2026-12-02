package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207492 Number of 7Xn 0..1 arrays avoiding 0 0 0 and 0 1 1 horizontally and 0 1 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A207492 extends ArraySelector {

  /** Construct the sequence. */
  public A207492() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 011", "011 110"), 1, n -> new int[] {7, n});
  }
}
