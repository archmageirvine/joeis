package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184488 Number of (n+1)X(n+1) 0..2 arrays with every 2X2 subblock sum greater than 4.
 * @author Gregory Morse
 */
public class A184488 extends ArraySelector {

  /** Construct the sequence. */
  public A184488() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM_GT, false, 4), 1, n -> new int[] {n + 1, n + 1});
  }
}
