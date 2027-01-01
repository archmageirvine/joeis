package irvine.oeis.a338;

import irvine.oeis.RecordPositionSequence;

/**
 * A338927 Locations of records in A338565.
 * @author Gregory Morse
 */
public class A338927 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A338927() {
    super(1, 1, new A338565());
  }
}
