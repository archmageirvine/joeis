package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362900 Number of nonisomorphic unordered pairs of fixed-point-free endofunctions on an n-set.
 * @author Gregory Morse
 */
public class A362900 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362900() {
    super(0, Maps.FIXED_POINT_FREE, false, Slice.PAIRS);
  }
}
