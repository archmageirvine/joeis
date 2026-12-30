package irvine.oeis.a090;

import irvine.oeis.FilterPositionSequence;

/**
 * A090421 Numbers that can be written in binary representation as concatenation of primes.
 * @author Gregory Morse
 */
public class A090421 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A090421() {
    super(1, 1, new A090418().skip(), v -> !v.isZero());
  }
}
