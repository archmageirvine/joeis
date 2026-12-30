package irvine.oeis.a218;

import irvine.oeis.RecordPositionSequence;

/**
 * A218546 The positions of records in A218545.
 * @author Gregory Morse
 */
public class A218546 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A218546() {
    super(1, 1, new A218545());
  }
}
