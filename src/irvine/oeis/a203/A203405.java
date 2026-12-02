package irvine.oeis.a203;

import irvine.oeis.BinaryPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203405 Number of (n+2)X8 binary arrays avoiding patterns 000 and 111 in rows and columns.
 * @author Gregory Morse
 */
public class A203405 extends ArraySelector {

  /** Construct the sequence. */
  public A203405() {
    super(1, new BinaryPatternArray(1, 1, 1, "000 111", "000 111"), 1, n -> new int[] {n + 2, 8});
  }
}
