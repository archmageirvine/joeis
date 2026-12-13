package irvine.oeis.a348;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a088.A088178;

/**
 * A348443 Indices of records in A088178.
 * @author Gregory Morse
 */
public class A348443 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A348443() {
    super(1, new A088178(), 1, false);
  }
}
