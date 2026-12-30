package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362647 Number of nonisomorphic multisets of permutations of an n-set with n permutations.
 * @author Gregory Morse
 */
public class A362647 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362647() {
    super(0, Maps.PERMUTATIONS, false, Slice.DIAGONAL);
  }
}
