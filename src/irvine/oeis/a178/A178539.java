package irvine.oeis.a178;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a169.A169819;

/**
 * A178539 Where records occur in A169819.
 * @author Gregory Morse
 */
public class A178539 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A178539() {
    super(1, new A169819(), 1, false);
  }
}
