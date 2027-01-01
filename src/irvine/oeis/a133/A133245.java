package irvine.oeis.a133;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a134.A134204;

/**
 * A133245 Where records occur in A134204.
 * @author Gregory Morse
 */
public class A133245 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A133245() {
    super(1, new A134204(), 0, false);
  }
}
