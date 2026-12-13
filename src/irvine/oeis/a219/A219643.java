package irvine.oeis.a219;

import irvine.oeis.RecordPositionSequence;

/**
 * A219643 Least inverse of A219642; a(n) = minimal i such that A219642(i) = n.
 * @author Gregory Morse
 */
public class A219643 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A219643() {
    super(0, new A219642(), 0, false);
  }
}
