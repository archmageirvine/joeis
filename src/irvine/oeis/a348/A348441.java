package irvine.oeis.a348;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a088.A088177;

/**
 * A348441 Indices of records in A088177.
 * @author Gregory Morse
 */
public class A348441 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A348441() {
    super(1, new A088177(), 1, false);
  }
}
