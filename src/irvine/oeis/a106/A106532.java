package irvine.oeis.a106;

import irvine.oeis.RecordPositionSequence;

/**
 * A106532 Where records occur in A106530.
 * @author Gregory Morse
 */
public class A106532 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A106532() {
    super(1, new A106530(), 1, false);
  }
}
