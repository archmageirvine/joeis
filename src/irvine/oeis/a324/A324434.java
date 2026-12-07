package irvine.oeis.a324;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A324434 Number of labeled cyclic chord diagrams with n chords such that every chord has length at least eight.
 * @author Gregory Morse
 */
public class A324434 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A324434() {
    super(0, 8, true);
  }
}
