package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A122560 Primes p such that p^2 is a sum of three successive primes, or primes in A076304.
 * @author Gregory Morse
 */
public class A122560 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A122560() {
    super(new A000040(), 3, Z::square);
  }
}
