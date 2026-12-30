package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362763 Array read by antidiagonals: T(n,k) is the number of nonisomorphic k-sets of permutations of an n-set.
 * @author Gregory Morse
 */
public class A362763 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362763() {
    super(0, Maps.PERMUTATIONS, true, Slice.ARRAY);
  }
}
