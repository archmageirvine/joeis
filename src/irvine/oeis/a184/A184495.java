package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184495 Number of (n+1)X8 0..2 arrays with every 2X2 subblock sum greater than 4.
 * @author Gregory Morse
 */
public class A184495 extends ArraySelector {

  /** Construct the sequence. */
  public A184495() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM_GT, false, 4), 1, n -> new int[] {n + 1, 8});
  }
}
