package irvine.oeis.a268;

import irvine.oeis.RecordSequence;

/**
 * A268497 Records in A268630 (= a(n)^2+a(n+1) is prime).
 * @author Gregory Morse
 */
public class A268497 extends RecordSequence {

  /** Construct the sequence. */
  public A268497() {
    super(0, new A268630());
  }
}
