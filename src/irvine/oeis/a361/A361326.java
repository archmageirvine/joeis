package irvine.oeis.a361;

import irvine.oeis.RecordPositionSequence;

/**
 * A361326 Indices of records in A361321.
 * @author Gregory Morse
 */
public class A361326 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A361326() {
    super(1, new A361321(), 1, false);
  }
}
