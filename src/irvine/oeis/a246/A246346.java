package irvine.oeis.a246;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a135.A135141;

/**
 * A246346 Positions of records in A135141.
 * @author Gregory Morse
 */
public class A246346 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A246346() {
    super(1, new A135141(), 1, false);
  }
}
