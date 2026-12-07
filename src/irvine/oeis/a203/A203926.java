package irvine.oeis.a203;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203926 Number of (n+1)X(n+1) 0..5 arrays with every 2X2 subblock having equal diagonal elements or equal antidiagonal elements.
 * @author Gregory Morse
 */
public class A203926 extends ArraySelector {

  /** Construct the sequence. */
  public A203926() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.EQUAL_DIAGONAL, false), 1, n -> new int[] {n + 1, n + 1});
  }
}
