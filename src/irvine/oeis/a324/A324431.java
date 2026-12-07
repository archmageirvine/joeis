package irvine.oeis.a324;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A324431 Number of labeled cyclic chord diagrams with n chords such that every chord has length at least five.
 * @author Gregory Morse
 */
public class A324431 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A324431() {
    super(0, 5, true);
  }
}
