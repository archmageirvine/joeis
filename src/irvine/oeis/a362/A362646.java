package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362646 Number of nonisomorphic unordered triples of permutations of an n-set.
 * @author Gregory Morse
 */
public class A362646 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362646() {
    super(0, Maps.PERMUTATIONS, false, Slice.TRIPLES);
  }
}
