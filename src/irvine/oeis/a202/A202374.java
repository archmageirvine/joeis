package irvine.oeis.a202;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202374 Number of (n+2)X6 binary arrays avoiding patterns 001 and 111 in rows and columns.
 * @author Gregory Morse
 */
public class A202374 extends ArraySelector {

  /** Construct the sequence. */
  public A202374() {
    super(1, new BinaryPatternArray(1, 1, 1, "001 111", "001 111"), 1, n -> new int[] {n + 2, 6});
  }
}
