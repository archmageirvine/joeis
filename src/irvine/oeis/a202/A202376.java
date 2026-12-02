package irvine.oeis.a202;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202376 Number of (n+2)X8 binary arrays avoiding patterns 001 and 111 in rows and columns.
 * @author Gregory Morse
 */
public class A202376 extends ArraySelector {

  /** Construct the sequence. */
  public A202376() {
    super(1, new BinaryPatternArray(1, 1, 1, "001 111", "001 111"), 1, n -> new int[] {n + 2, 8});
  }
}
