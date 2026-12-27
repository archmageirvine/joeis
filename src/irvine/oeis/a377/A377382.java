package irvine.oeis.a377;

import irvine.oeis.InverseSequence;

/**
 * A377382 a(n) is the smallest number k for which exactly n of its divisors are interprime numbers (A024675).
 * @author Gregory Morse
 */
public class A377382 extends InverseSequence {

  /** Construct the sequence. */
  public A377382() {
    super(0, 0, new A377381(), 1);
  }
}
