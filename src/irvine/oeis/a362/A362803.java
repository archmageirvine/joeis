package irvine.oeis.a362;

import irvine.oeis.RecordPositionSequence;

/**
 * A362803 Indices of records in A362802.
 * @author Gregory Morse
 */
public class A362803 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A362803() {
    super(1, new A362802(), 1, false);
  }
}
