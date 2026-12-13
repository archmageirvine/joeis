package irvine.oeis.a118;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.a124.A124010;

/**
 * A118914 Table of the prime signatures (sorted lists of exponents of distinct prime factors) of the positive integers.
 * @author Gregory Morse
 */
public class A118914 extends A124010 {

  /** Construct the sequence. */
  public A118914() {
    super(2);
  }

  @Override
  protected Z[] row(final long n) {
    return Arrays.stream(FactorUtils.sortedPrimeSignature(Z.valueOf(n))).mapToObj(Z::valueOf).toArray(Z[]::new);
  }
}
