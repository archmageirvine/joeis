package irvine.oeis.a369;

import irvine.oeis.RecordPositionSequence;

/**
 * A369063 Positions of records in A369054.
 * @author Gregory Morse
 */
public class A369063 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A369063() {
    super(1, new A369054(), 0, false);
  }
}
