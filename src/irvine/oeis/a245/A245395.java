package irvine.oeis.a245;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a125.A125717;

/**
 * A245395 Where record values occur in A125717.
 * @author Gregory Morse
 */
public class A245395 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A245395() {
    super(1, new A125717(), 0, false);
  }
}
