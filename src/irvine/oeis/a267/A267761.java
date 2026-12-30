package irvine.oeis.a267;

import irvine.oeis.RecordSequence;

/**
 * A267761 Records in A267760 (last digit of a(n) + first digit of a(n+1) occurs as substring in a(n+1)).
 * @author Gregory Morse
 */
public class A267761 extends RecordSequence {

  /** Construct the sequence. */
  public A267761() {
    super(1, new A267760());
  }
}
