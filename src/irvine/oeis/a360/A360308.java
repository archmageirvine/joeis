package irvine.oeis.a360;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A360308 Number T(n,k) of permutations of [n] whose descent set is the k-th finite subset of positive integers in Gray order; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=ceiling(2^(n-1))-1, read by rows.
 * @author Gregory Morse
 */
public class A360308 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A360308() {
    super(Order.GRAY, false, false);
  }
}
