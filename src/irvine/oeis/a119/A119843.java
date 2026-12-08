package irvine.oeis.a119;

import irvine.oeis.RecordPositionSequence;

/**
 * A119843 A119842(n) sets a new record.
 * @author Gregory Morse
 */
public class A119843 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A119843() {
    super(1, 1, new A119842());
  }
}
