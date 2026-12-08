package irvine.oeis.a111;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a109.A109890;

/**
 * A111243 Where records appear in A109890.
 * @author Gregory Morse
 */
public class A111243 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A111243() {
    super(1, 1, new A109890());
  }
}
