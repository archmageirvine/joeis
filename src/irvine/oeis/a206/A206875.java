package irvine.oeis.a206;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206875 Number of 6 X n 0..1 arrays avoiding 0 0 0 horizontally and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A206875 extends ArraySelector {

  /** Construct the sequence. */
  public A206875() {
    super(1, new BinaryPatternArray(1, 1, 1, "000", "101"), 1, n -> new int[] {6, n});
  }
}
