package irvine.oeis.a206;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206881 Number of nX6 0..1 arrays avoiding 0 1 0 horizontally and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A206881 extends ArraySelector {

  /** Construct the sequence. */
  public A206881() {
    super(1, new BinaryPatternArray(1, 1, 1, "010", "101"), 1, n -> new int[] {n, 6});
  }
}
