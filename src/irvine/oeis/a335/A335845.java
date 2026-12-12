package irvine.oeis.a335;

import irvine.oeis.DescentSetPermutationSequence;

/**
 * A335845 Irregular triangular array T(n,k) read by rows.  Row n gives the number of permutations of {1,2,...,n} whose descent set is S for each subset S of {1,2,...,n-1} where the subsets are ordered first by size and then lexicographically (Cf. A082185).
 * @author Gregory Morse
 */
public class A335845 extends DescentSetPermutationSequence {

  /** Construct the sequence. */
  public A335845() {
    super(Order.SIZE_LEX, false, false);
  }
}
