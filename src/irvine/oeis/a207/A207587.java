package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207587 Number of nX6 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 0 1 and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A207587 extends ArraySelector {

  /** Construct the sequence. */
  public A207587() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 001", "001 111"), 1, n -> new int[] {n, 6});
  }
}
