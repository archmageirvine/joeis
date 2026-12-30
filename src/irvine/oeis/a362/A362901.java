package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362901 Number of nonisomorphic unordered triples of fixed-point-free endofunctions on an n-set.
 * @author Gregory Morse
 */
public class A362901 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362901() {
    super(0, Maps.FIXED_POINT_FREE, false, Slice.TRIPLES);
  }
}
