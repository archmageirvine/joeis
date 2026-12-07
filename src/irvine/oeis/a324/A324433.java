package irvine.oeis.a324;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A324433 Number of labeled cyclic chord diagrams with n chords such that every chord has length at least seven.
 * @author Gregory Morse
 */
public class A324433 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A324433() {
    super(0, 7, true);
  }
}
