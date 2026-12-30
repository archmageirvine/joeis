package irvine.oeis.a317;

import irvine.oeis.RecordPositionSequence;

/**
 * A317827 Positions of records in A317826, computed from its term A317826(1) = 1 onward.
 * @author Gregory Morse
 */
public class A317827 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A317827() {
    super(1, new A317826().skip(), 1, false);
  }
}
