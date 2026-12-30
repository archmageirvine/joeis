package irvine.oeis.a090;

import irvine.oeis.FilterPositionSequence;

/**
 * A090420 Numbers having a unique representation as concatenation of primes in binary.
 * @author Gregory Morse
 */
public class A090420 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A090420() {
    super(1, 1, new A090418().skip(), 1);
  }
}
