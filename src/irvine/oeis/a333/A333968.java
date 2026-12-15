package irvine.oeis.a333;

import irvine.oeis.RecordPositionSequence;

/**
 * A333968 Where records occur in A333626.
 * @author Gregory Morse
 */
public class A333968 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A333968() {
    super(new A333626(), 1);
  }
}
