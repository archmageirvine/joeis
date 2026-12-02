package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251209 Number of (n+1)X(7+1) 0..2 arrays with every 2X2 subblock summing to a nonzero multiple of 2.
 * @author Gregory Morse
 */
public class A251209 extends ArraySelector {

  /** Construct the sequence. */
  public A251209() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM_MULTIPLE, false, 2), 1, n -> new int[] {n + 1, 8});
  }
}
