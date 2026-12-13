package irvine.oeis.a120;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a119.A119999;

/**
 * A120001 Where record values of A119999 occur.
 * @author Gregory Morse
 */
public class A120001 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A120001() {
    super(1, new A119999(), 0, false);
  }
}
