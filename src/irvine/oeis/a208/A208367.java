package irvine.oeis.a208;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208367 Number of nX6 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 0 1 and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A208367 extends ArraySelector {

  /** Construct the sequence. */
  public A208367() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 001", "001 010"), 1, n -> new int[] {n, 6});
  }
}
