package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362764 Number of nonisomorphic 2-sets of permutations of an n-set.
 * @author Gregory Morse
 */
public class A362764 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362764() {
    super(1, Maps.PERMUTATIONS, true, Slice.PAIRS);
  }
}
