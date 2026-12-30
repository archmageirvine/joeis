package irvine.oeis.a268;

import irvine.oeis.RecordPositionSequence;

/**
 * A268496 Indices of records in A268630 (= a(n)^2+a(n+1) is prime).
 * @author Gregory Morse
 */
public class A268496 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A268496() {
    super(0, 0, new A268630());
  }
}
