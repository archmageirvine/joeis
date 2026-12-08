package irvine.oeis.a350;

import irvine.oeis.PrependSequence;
import irvine.oeis.RecordSequence;

/**
 * A350619 Record high values in A350877.
 * @author Gregory Morse
 */
public class A350619 extends RecordSequence {

  /** Construct the sequence. */
  public A350619() {
    // A division can never yield a record.
    super(1, new PrependSequence(new A350618(), 1L), false);
  }
}
