package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362766 Number of nonisomorphic sets of permutations of an n-set.
 * @author Gregory Morse
 */
public class A362766 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362766() {
    super(0, Maps.PERMUTATIONS, true, Slice.ALL);
  }
}
