package irvine.oeis.a103;

import irvine.oeis.RecordPositionSequence;

/**
 * A103843 Positions of records in A103840.
 * @author Gregory Morse
 */
public class A103843 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A103843() {
    super(1, new A103840(), 0, false);
  }
}
