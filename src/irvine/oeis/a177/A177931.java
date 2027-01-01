package irvine.oeis.a177;

import irvine.oeis.RecordPositionSequence;

/**
 * A177931 Locations of records in A177930.
 * @author Gregory Morse
 */
public class A177931 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A177931() {
    super(1, 1, new A177930());
  }
}
