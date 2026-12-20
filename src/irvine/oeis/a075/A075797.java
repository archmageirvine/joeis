package irvine.oeis.a075;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001597;

/**
 * A075797 Number of n-digit perfect powers with distinct digits.
 * @author Georg Fischer
 */
public class A075797 extends FiniteSequence {

  /** Construct the sequence. */
  public A075797() {
    super(1, FINITE, new Z[0]);
    final A001597 powers = new A001597();
    final long[] counts = new long[11];
    long n;
    while ((n = powers.next().longValueExact()) < 10000000000L) {
      final int length = Functions.DIGIT_LENGTH.i(n);
      if (Integer.bitCount(Functions.SYNDROME.i(n)) == length) {
        ++counts[length - 1];
      }
    }
    for (final long count : counts) {
      add(Z.valueOf(count));
    }
  }
}
