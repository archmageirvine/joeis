package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362898 Number of nonisomorphic unordered triples of endofunctions on an n-set.
 * @author Gregory Morse
 */
public class A362898 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362898() {
    super(0, Maps.FUNCTIONS, false, Slice.TRIPLES);
  }
}
