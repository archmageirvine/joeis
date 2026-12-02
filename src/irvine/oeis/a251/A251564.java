package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251564 Number of (n+1) X (3+1) 0..7 arrays with every 2 X 2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251564 extends ArraySelector {

  /** Construct the sequence. */
  public A251564() {
    super(1, new BlockConstraintArray(1, 1, 1, 8, Rule.SUM_PRIME, false), 1, n -> new int[] {n + 1, 4});
  }
}
