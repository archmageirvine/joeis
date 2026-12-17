package irvine.oeis.a066;

import irvine.oeis.FilterPositionSequence;

/**
 * A066269 Indices of primes in A066268.
 * @author Georg Fischer
 */
public class A066269 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A066269() {
    super(1, 1, new A066268(), PRIME);
  }
}
