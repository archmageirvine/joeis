package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362759 Array read by antidiagonals: T(n,k) is the number of nonisomorphic multisets of derangements of an n-set with k derangements.
 * @author Gregory Morse
 */
public class A362759 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362759() {
    super(0, Maps.DERANGEMENTS, false, Slice.ARRAY);
  }
}
