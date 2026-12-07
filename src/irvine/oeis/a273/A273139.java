package irvine.oeis.a273;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a269.A269526;

/**
 * A273139 Where records occur in A269526.
 * @author Gregory Morse
 */
public class A273139 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A273139() {
    super(1, new A269526(), 1, false);
  }
}
