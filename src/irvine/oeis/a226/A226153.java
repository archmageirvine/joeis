package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000027;
import irvine.oeis.prime.ConsecutivePrimeSumFilter;

/**
 * A226153 Numbers n such that triangular(n) is an average of 4 consecutive primes.
 * @author Gregory Morse
 */
public class A226153 extends ConsecutivePrimeSumFilter {

  /** Construct the sequence. */
  public A226153() {
    super(new A000027(), 4, n -> Functions.TRIANGULAR.z(n).multiply(4));
  }
}
