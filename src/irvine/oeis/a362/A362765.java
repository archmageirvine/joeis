package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362765 Number of nonisomorphic 3-sets of permutations of an n-set.
 * @author Gregory Morse
 */
public class A362765 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362765() {
    super(1, Maps.PERMUTATIONS, true, Slice.TRIPLES);
  }
}
