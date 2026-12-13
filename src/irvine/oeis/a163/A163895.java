package irvine.oeis.a163;

import irvine.oeis.RecordPositionSequence;

/**
 * A163895 Positions where A163894 obtains record values.
 * @author Gregory Morse
 */
public class A163895 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A163895() {
    super(0, 0, new A163894());
  }
}
