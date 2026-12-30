package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362650 Number of nonisomorphic unordered triples of involutions on an n-set.
 * @author Gregory Morse
 */
public class A362650 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362650() {
    super(0, Maps.INVOLUTIONS, false, Slice.TRIPLES);
  }
}
