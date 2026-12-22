package irvine.oeis.a257;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;

/**
 * A257457 Indices of primes in A257339.
 * @author Gregory Morse
 */
public class A257457 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257457() {
    super(1, 1, new A257339(), FilterSequence.PRIME);
  }
}
