package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A301975 Numbers whose abundance is divisible by its number of divisors.
 * @author Gregory Morse
 */
public class A301975 extends FilterSequence {

  /** Construct the sequence. */
  public A301975() {
    super(1, new A000027(), k -> Functions.SIGMA1.z(k).subtract(k.multiply2()).mod(Functions.SIGMA0.z(k)).isZero());
  }
}
