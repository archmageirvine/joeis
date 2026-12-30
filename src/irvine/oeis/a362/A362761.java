package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362761 Number of nonisomorphic unordered triples of derangements of an n-set.
 * @author Gregory Morse
 */
public class A362761 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362761() {
    super(0, Maps.DERANGEMENTS, false, Slice.TRIPLES);
  }
}
