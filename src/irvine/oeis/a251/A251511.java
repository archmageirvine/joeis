package irvine.oeis.a251;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251511 Number of (n+1)X(4+1) 0..4 arrays with every 2X2 subblock summing to a prime.
 * @author Gregory Morse
 */
public class A251511 extends ArraySelector {

  /** Construct the sequence. */
  public A251511() {
    super(1, new BlockConstraintArray(1, 1, 1, 5, Rule.SUM_PRIME, false), 1, n -> new int[] {n + 1, 5});
  }
}
