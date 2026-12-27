package irvine.oeis.a361;

import irvine.oeis.RecordPositionSequence;

/**
 * A361516 Indices of records in A361511.
 * @author Gregory Morse
 */
public class A361516 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A361516() {
    super(1, 1, new A361511());
  }
}
