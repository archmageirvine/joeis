package irvine.oeis.a203;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203795 Number of (n+1) X 8 0..3 arrays with every 2 X 2 subblock having equal diagonal elements or equal antidiagonal elements.
 * @author Gregory Morse
 */
public class A203795 extends ArraySelector {

  /** Construct the sequence. */
  public A203795() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.EQUAL_DIAGONAL, false, true), 1, n -> new int[] {n + 1, 8});
  }
}
