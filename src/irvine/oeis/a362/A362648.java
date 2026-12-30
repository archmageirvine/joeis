package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362648 Array read by antidiagonals: T(n,k) is the number of nonisomorphic multisets of involutions on an n-set with k involutions.
 * @author Gregory Morse
 */
public class A362648 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362648() {
    super(0, Maps.INVOLUTIONS, false, Slice.ARRAY);
  }
}
