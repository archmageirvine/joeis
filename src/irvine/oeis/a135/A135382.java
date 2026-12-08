package irvine.oeis.a135;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RecordSequence;
import irvine.oeis.a133.A133500;

/**
 * A135382 Records in A135381.
 * @author Gregory Morse
 */
public class A135382 extends RecordSequence {

  /** Construct the sequence. */
  public A135382() {
    super(1, new LambdaSequence(A133500::highPoint));
  }
}
