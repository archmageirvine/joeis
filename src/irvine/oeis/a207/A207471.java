package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207471 Number of 7 X n 0..1 arrays avoiding 0 0 0 and 0 1 1 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207471 extends ArraySelector {

  /** Construct the sequence. */
  public A207471() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 011", "010 101"), 1, n -> new int[] {7, n});
  }
}
