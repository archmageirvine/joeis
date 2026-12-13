package irvine.oeis.a392;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A392945 Irregular triangular array T(n,k) read by rows. Row n gives the number of permutations of {1,2,...,n} whose descent set is contained in S for each subset S of {1,2,...,n-1} where the subsets are ordered first by size and then lexicographically (Cf. A082185).
 * @author Gregory Morse
 */
public class A392945 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A392945() {
    super(Order.SIZE_LEX, true, false);
  }
}
