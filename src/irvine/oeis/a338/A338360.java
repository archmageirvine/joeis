package irvine.oeis.a338;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a280.A280985;

/**
 * A338360 Indices of records in A280985.
 * @author Gregory Morse
 */
public class A338360 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A338360() {
    super(new A280985(), 1);
  }
}
