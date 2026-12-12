package irvine.oeis.a091;

import irvine.oeis.RecordPositionSequence;

/**
 * A091053 Where records occur in A091023.
 * @author Gregory Morse
 */
public class A091053 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A091053() {
    super(new A091023(), 1);
  }
}
