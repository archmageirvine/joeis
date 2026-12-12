package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexFilter;

/**
 * A338552 Non-powers of primes whose prime indices have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A338552 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A338552() {
    super(1, p -> p.distinct() > 1 && p.gcd(0).compareTo(Z.ONE) > 0);
  }
}
