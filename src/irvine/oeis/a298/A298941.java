package irvine.oeis.a298;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.CompositionParts;

/**
 * A298941 Number of permutations of the multiset of prime factors of n &gt; 1 that are Lyndon words.
 * @author Gregory Morse
 */
public class A298941 extends AbstractSequence {

  private long mN = 1;

  /** Construct the sequence. */
  public A298941() {
    super(2);
  }

  @Override
  public Z next() {
    final int[] parts = CompositionParts.primeExponents(Z.valueOf(++mN));
    final int n = Arrays.stream(parts).sum();
    final int gcd = Arrays.stream(parts).reduce(0, (a, b) -> Functions.GCD.i(a, b));
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(gcd).divisors()) {
      final int d = dd.intValueExact();
      Z count = Functions.FACTORIAL.z(n / d);
      for (final int part : parts) {
        count = count.divide(Functions.FACTORIAL.z(part / d));
      }
      sum = sum.add(count.multiply(Functions.MOBIUS.i(d)));
    }
    return sum.divide(n);
  }
}
