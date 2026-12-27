package irvine.oeis.a092;

import irvine.oeis.a000.A000040;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A092740 Primes p such that p^2 - 1 is the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A092740 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A092740() {
    super(new A000040(), 2, p -> p.square().subtract(1));
  }
}
