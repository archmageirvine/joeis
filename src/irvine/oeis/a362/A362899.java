package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362899 Array read by antidiagonals: T(n,k) is the number of nonisomorphic multisets of fixed-point-free endofunctions on an n-set with k endofunctions.
 * @author Gregory Morse
 */
public class A362899 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362899() {
    super(0, Maps.FIXED_POINT_FREE, false, Slice.ARRAY);
  }
}
