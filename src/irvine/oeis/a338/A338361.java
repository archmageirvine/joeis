package irvine.oeis.a338;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a283.A283312;

/**
 * A338361 Indices of primes in A283312.
 * @author Gregory Morse
 */
public class A338361 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A338361() {
    super(1, new A283312(), FilterSequence.PRIME);
  }
}
