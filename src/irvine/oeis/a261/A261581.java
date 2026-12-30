package irvine.oeis.a261;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A261581 Primes such that z(p) is not divisible by 4 where z(n) is A214028(n), the smallest k such that n divides A000129(k), the k-th Pell number.
 * @author Gregory Morse
 */
public class A261581 extends FilterSequence {

  /** Construct the sequence. */
  public A261581() {
    super(1, new A000040(), p -> QuadraticFibonacci.primeRank(2, p).mod(4) != 0);
  }
}
