package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000027;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A226145 Numbers k such that triangular(k) is a sum of three successive primes.
 * @author Gregory Morse
 */
public class A226145 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A226145() {
    super(new A000027(), 3, n -> Functions.TRIANGULAR.z(n));
  }
}
