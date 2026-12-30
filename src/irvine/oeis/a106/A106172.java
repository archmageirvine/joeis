package irvine.oeis.a106;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a107.A107058;

/**
 * A106172 Positions of records in A107058.
 * @author Gregory Morse
 */
public class A106172 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A106172() {
    super(1, new A107058(), 1, false);
  }
}
