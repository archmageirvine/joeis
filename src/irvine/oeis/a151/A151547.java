package irvine.oeis.a151;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a160.A160256;

/**
 * A151547 Indices of records in A160256.
 * @author Gregory Morse
 */
public class A151547 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A151547() {
    super(1, new A160256(), 1, false);
  }
}
