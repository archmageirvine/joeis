package irvine.oeis.a324;

import irvine.oeis.ShortChordExclusionSequence;

/**
 * A324432 Number of labeled cyclic chord diagrams with n chords such that every chord has length at least six.
 * @author Gregory Morse
 */
public class A324432 extends ShortChordExclusionSequence {

  /** Construct the sequence. */
  public A324432() {
    super(0, 6, true);
  }
}
