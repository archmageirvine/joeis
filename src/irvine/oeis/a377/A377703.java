package irvine.oeis.a377;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a345.A345531;

/**
 * A377703 First differences of the sequence A345531(k) = least prime-power greater than the k-th prime.
 * @author Gregory Morse
 */
public class A377703 extends DifferenceSequence {

  /** Construct the sequence. */
  public A377703() {
    super(1, new A345531());
  }
}
