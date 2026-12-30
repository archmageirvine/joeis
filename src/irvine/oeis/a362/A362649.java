package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362649 Number of nonisomorphic unordered pairs of involutions on an n-set.
 * @author Gregory Morse
 */
public class A362649 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362649() {
    super(0, Maps.INVOLUTIONS, false, Slice.PAIRS);
  }
}
