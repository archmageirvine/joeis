package irvine.oeis.a266;

import irvine.oeis.RecordPositionSequence;

/**
 * A266345 Positions of records in A266344.
 * @author Gregory Morse
 */
public class A266345 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A266345() {
    super(1, new A266344(), 1, false);
  }
}
