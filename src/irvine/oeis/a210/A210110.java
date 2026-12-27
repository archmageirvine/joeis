package irvine.oeis.a210;

import irvine.oeis.a000.A000040;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A210110 Primes p such that 2p*(p+1) is the sum of 2 successive primes.
 * @author Gregory Morse
 */
public class A210110 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A210110() {
    super(new A000040(), 2, p -> p.multiply(p.add(1)).multiply2());
  }
}
