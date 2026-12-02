package irvine.oeis.a207;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207425 Number of nX7 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A207425 extends ArraySelector {

  /** Construct the sequence. */
  public A207425() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 010", "001 010"), 1, n -> new int[] {n, 7});
  }
}
