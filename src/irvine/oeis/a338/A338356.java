package irvine.oeis.a338;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a283.A283312;

/**
 * A338356 Indices of records in A283312.
 * @author Gregory Morse
 */
public class A338356 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A338356() {
    super(new A283312(), 1);
  }
}
