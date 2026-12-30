package irvine.oeis.a362;

import irvine.oeis.RecordPositionSequence;

/**
 * A362133 Smallest indices k where A362131(k) = A362132(n).
 * @author Gregory Morse
 */
public class A362133 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A362133() {
    super(1, 1, new A362131());
  }
}
