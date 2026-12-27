package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A140458 Primes p such that p^2 is a sum of 5 successive primes.
 * @author Gregory Morse
 */
public class A140458 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A140458() {
    super(new A000040(), 5, Z::square);
  }
}
