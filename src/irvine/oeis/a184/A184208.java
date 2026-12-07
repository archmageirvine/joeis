package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184208 Number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock sum greater than 6.
 * @author Gregory Morse
 */
public class A184208 extends ArraySelector {

  /** Construct the sequence. */
  public A184208() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.SUM_GT, false, 6), 1, n -> new int[] {n + 1, n + 1});
  }
}
