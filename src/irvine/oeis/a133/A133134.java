package irvine.oeis.a133;

import irvine.oeis.RecordPositionSequence;

/**
 * A133134 Where records occur in A133048.
 * @author Gregory Morse
 */
public class A133134 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A133134() {
    super(1, new A133048(), 0, false);
  }
}
