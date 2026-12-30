package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362897 Array read by antidiagonals: T(n,k) is the number of nonisomorphic multisets of endofunctions on an n-set with k endofunctions.
 * @author Gregory Morse
 */
public class A362897 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362897() {
    super(0, Maps.FUNCTIONS, false, Slice.ARRAY);
  }
}
