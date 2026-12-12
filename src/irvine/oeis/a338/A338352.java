package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a280.A280985;

/**
 * A338352 Indices of primes in A280985.
 * @author Gregory Morse
 */
public class A338352 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338352() {
    super(1, new A280985(), FilterSequence.PRIME);
  }
}
