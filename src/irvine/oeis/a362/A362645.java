package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362645 Number of nonisomorphic unordered pairs of permutations of an n-set.
 * @author Gregory Morse
 */
public class A362645 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362645() {
    super(0, Maps.PERMUTATIONS, false, Slice.PAIRS);
  }
}
