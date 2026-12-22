package irvine.oeis.a377;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a228.A228407;

/**
 * A377926 Indices of records in A228407.
 * @author Gregory Morse
 */
public class A377926 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A377926() {
    super(1, new A228407(), 0, false);
  }
}
