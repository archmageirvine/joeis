package irvine.oeis.a362;

import irvine.oeis.MapConjugacySequence;

/**
 * A362760 Number of nonisomorphic unordered pairs of derangements of an n-set.
 * @author Gregory Morse
 */
public class A362760 extends MapConjugacySequence {

  /** Construct the sequence. */
  public A362760() {
    super(0, Maps.DERANGEMENTS, false, Slice.PAIRS);
  }
}
