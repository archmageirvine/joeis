package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362644 Array read by antidiagonals: T(n,k) is the number of nonisomorphic multisets of permutations of an n-set with k permutations.
 * @author Gregory Morse
 */
public class A362644 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362644() {
    super(0, Maps.PERMUTATIONS, false, Slice.ARRAY);
  }
}
