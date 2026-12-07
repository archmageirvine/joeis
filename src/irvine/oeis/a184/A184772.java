package irvine.oeis.a184;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A184772 Number of (n+1)X9 0..3 arrays with every 2X2 subblock singular.
 * @author Gregory Morse
 */
public class A184772 extends ArraySelector {

  /** Construct the sequence. */
  public A184772() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.SINGULAR, false), 1, n -> new int[] {n + 1, 9});
  }
}
