package irvine.oeis.a324;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A324430 Number of labeled cyclic chord diagrams with n chords such that every chord has length at least four.
 * @author Gregory Morse
 */
public class A324430 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A324430() {
    super(0, 4, true);
  }
}
