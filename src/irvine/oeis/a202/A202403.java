package irvine.oeis.a202;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202403 Number of (n+2) X 7 binary arrays avoiding patterns 000 and 010 in rows and columns.
 * @author Gregory Morse
 */
public class A202403 extends ArraySelector {

  /** Construct the sequence. */
  public A202403() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 010", "000 010"), 1, n -> new int[] {n + 2, 7});
  }
}
