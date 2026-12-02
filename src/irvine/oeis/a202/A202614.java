package irvine.oeis.a202;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202614 Number of (n+2)X8 binary arrays avoiding patterns 001 and 010 in rows and columns.
 * @author Gregory Morse
 */
public class A202614 extends ArraySelector {

  /** Construct the sequence. */
  public A202614() {
    super(1, new BinaryPatternArray(1, 1, 1, "001 010", "001 010"), 1, n -> new int[] {n + 2, 8});
  }
}
