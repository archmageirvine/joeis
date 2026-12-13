package irvine.oeis.a222;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a114.A114183;

/**
 * A222194 Where records occur in A114183.
 * @author Gregory Morse
 */
public class A222194 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A222194() {
    super(1, new A114183(), 1, false);
  }
}
