package irvine.oeis.a203;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203886 Number of (n+1)X8 0..6 arrays with every 2X2 subblock having equal diagonal elements or equal antidiagonal elements.
 * @author Gregory Morse
 */
public class A203886 extends ArraySelector {

  /** Construct the sequence. */
  public A203886() {
    super(1, new BlockConstraintArray(1, 1, 1, 7, Rule.EQUAL_DIAGONAL, false), 1, n -> new int[] {n + 1, 8});
  }
}
