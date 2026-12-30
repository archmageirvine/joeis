package irvine.oeis.a119;

import irvine.oeis.RecordPositionSequence;

/**
 * A119793 Where record values of A119791 occur.
 * @author Gregory Morse
 */
public class A119793 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A119793() {
    super(1, new A119791(), 1, false);
  }
}
