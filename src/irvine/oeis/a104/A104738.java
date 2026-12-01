package irvine.oeis.a104;

import irvine.oeis.RecordPositionSequence;

/**
 * A104738 Positions of records in A104706.
 * @author Gregory Morse
 */
public class A104738 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A104738() {
    super(1, new A104706(), 1, false);
  }
}
