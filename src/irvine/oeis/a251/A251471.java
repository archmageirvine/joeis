package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251471 Number of (n+1) X (4+1) 0..5 arrays with every 2 X 2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251471 extends ArraySelector {

  /** Construct the sequence. */
  public A251471() {
    super(1, new BlockConstraintArray(1, 1, 1, 6, Rule.SUM_PRIME, false), 1, n -> new int[] {n + 1, 5});
  }
}
