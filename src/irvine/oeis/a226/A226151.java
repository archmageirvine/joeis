package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000027;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A226151 Numbers k such that triangular(k) is a sum of 4 consecutive primes.
 * @author Gregory Morse
 */
public class A226151 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A226151() {
    super(new A000027(), 4, n -> Functions.TRIANGULAR.z(n));
  }
}
