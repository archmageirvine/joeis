package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362902 Number of nonisomorphic multisets of fixed-point-free endofunctions on an n-set with n endofunctions.
 * @author Gregory Morse
 */
public class A362902 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362902() {
    super(0, Maps.FIXED_POINT_FREE, false, Slice.DIAGONAL);
  }
}
