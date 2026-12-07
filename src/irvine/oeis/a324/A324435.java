package irvine.oeis.a324;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A324435 Number of labeled cyclic chord diagrams with n chords such that every chord has length at least nine.
 * @author Gregory Morse
 */
public class A324435 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A324435() {
    super(0, 9, true);
  }
}
