package irvine.oeis.a135;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a133.A133500;

/**
 * A135383 Where records occur in A135381.
 * @author Gregory Morse
 */
public class A135383 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A135383() {
    super(new LambdaSequence(A133500::highPoint), 0);
  }
}
