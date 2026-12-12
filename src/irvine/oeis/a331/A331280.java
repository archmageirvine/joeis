package irvine.oeis.a331;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.factor.util.FactorUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A331280 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A278220(i) = A278220(j) for all i, j.
 * @author Gregory Morse
 */
public class A331280 extends RestrictedGrowthTransformSequence {

  private static Z signature(final long n) {
    if (n == 1) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final int top = Functions.PRIME_PI.i(primes[primes.length - 1]);
    final int[] runs = new int[primes.length + 1];
    int start = 0;
    int count = 0;
    // The Gray word has one set bit per radix-prime column. Its runs
    // break at a gap, i.e. at a nonzero exponent above the bottom
    // column, except that the highest column must have exponent > 1.
    for (final Z p : primes) {
      final int j = Functions.PRIME_PI.i(p);
      if (j > 1 && (j < top || fs.getExponent(p) > 1)) {
        runs[count++] = j - 1 - start;
        start = j - 1;
      }
    }
    runs[count++] = top - start;
    Arrays.sort(runs, 0, count);
    return FactorUtils.signatureToZ(Arrays.copyOf(runs, count));
  }

  /** Construct the sequence. */
  public A331280() {
    super(1, new LambdaSequence(1, A331280::signature));
  }
}
