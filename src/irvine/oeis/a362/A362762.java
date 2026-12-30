package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362762 Number of nonisomorphic multisets of derangements of an n-set with n derangements.
 * @author Gregory Morse
 */
public class A362762 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362762() {
    super(0, Maps.DERANGEMENTS, false, Slice.DIAGONAL);
  }
}
