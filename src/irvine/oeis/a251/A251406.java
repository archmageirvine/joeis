package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251406 Number of (n+1) X (4+1) 0..2 arrays with every 2 X 2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251406 extends ArraySelector {

  /** Construct the sequence. */
  public A251406() {
    super(1, new BlockConstraintArray(1, 1, 1, 3, Rule.SUM_PRIME, false), 1, n -> new int[] {n + 1, 5});
  }
}
