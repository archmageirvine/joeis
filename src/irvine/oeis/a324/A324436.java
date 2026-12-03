package irvine.oeis.a324;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A324436 Number of labeled cyclic chord diagrams with n chords such that every chord has length at least ten.
 * @author Gregory Morse
 */
public class A324436 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A324436() {
    super(0, 10, true);
  }
}
