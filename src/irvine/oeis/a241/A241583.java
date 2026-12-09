package irvine.oeis.a241;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a131.A131644;

/**
 * A241583 Where records occur in A131644.
 * @author Gregory Morse
 */
public class A241583 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A241583() {
    super(1, new A131644(), 1, false);
  }
}
