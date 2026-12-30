package irvine.oeis.a372;

import irvine.oeis.RecordPositionSequence;

/**
 * A372741 Coreful highly touchable numbers: numbers m &gt; 0 such that a record number of numbers k have m as the sum of the aliquot coreful divisors (A336563) of k.
 * @author Gregory Morse
 */
public class A372741 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A372741() {
    super(1, 1, new A372739());
  }
}
