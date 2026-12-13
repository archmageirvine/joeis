package irvine.oeis.a180;

import irvine.oeis.RecordPositionSequence;

/**
 * A180081 Where record values occur in A180076.
 * @author Gregory Morse
 */
public class A180081 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A180081() {
    super(1, new A180076(), 0, false);
  }
}
