package irvine.oeis.a382;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a277.A277847;

/**
 * A382017 Record positions in A277847.
 * @author Gregory Morse
 */
public class A382017 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A382017() {
    super(1, new A277847(), 1, false);
  }
}
