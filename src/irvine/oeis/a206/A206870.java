package irvine.oeis.a206;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206870 Number of nX7 0..1 arrays avoiding 0 0 0 horizontally and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A206870 extends ArraySelector {

  /** Construct the sequence. */
  public A206870() {
    super(1, new BinaryPatternArray(1, 1, 1, "000", "101"), 1, n -> new int[] {n, 7});
  }
}
