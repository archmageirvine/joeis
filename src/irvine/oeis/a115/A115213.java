package irvine.oeis.a115;

import irvine.oeis.RecordPositionSequence;

/**
 * A115213 Where record values occur in A113504.
 * @author Gregory Morse
 */
public class A115213 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A115213() {
    super(1, A115212.binaryCounts(), 0, false);
  }
}
