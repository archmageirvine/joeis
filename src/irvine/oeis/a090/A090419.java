package irvine.oeis.a090;

import irvine.oeis.FilterPositionSequence;

/**
 * A090419 Numbers that cannot be written in binary representation as concatenation of primes.
 * @author Gregory Morse
 */
public class A090419 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A090419() {
    super(1, 1, new A090418().skip(), 0);
  }
}
