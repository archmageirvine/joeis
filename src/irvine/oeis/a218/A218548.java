package irvine.oeis.a218;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a213.A213726;

/**
 * A218548 Positions of records in A213726.
 * @author Gregory Morse
 */
public class A218548 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A218548() {
    super(1, 0, new A213726());
  }
}
