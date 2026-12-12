package irvine.oeis.a390;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A390552 Irregular triangular array read by rows. T(n,k) is the total number of inversions over the permutations of [n] whose descent set is S for each subset S of {1,2,...,n-1} where the subsets are ordered first by size and then lexicographically (Cf. A082185).
 * @author Gregory Morse
 */
public class A390552 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A390552() {
    super(Order.SIZE_LEX, false, true);
  }
}
