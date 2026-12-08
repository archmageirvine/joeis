package irvine.oeis.a133;

import irvine.oeis.RecordPositionSequence;

/**
 * A133505 Numbers where records occur in A133500.
 * @author Gregory Morse
 */
public class A133505 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A133505() {
    super(new A133500(), 0);
  }
}
