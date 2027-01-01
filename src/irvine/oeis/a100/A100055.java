package irvine.oeis.a100;

import irvine.oeis.RecordPositionSequence;

/**
 * A100055 Where records occur in A100053.
 * @author Gregory Morse
 */
public class A100055 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A100055() {
    super(0, new A100053(), 0, false);
  }
}
