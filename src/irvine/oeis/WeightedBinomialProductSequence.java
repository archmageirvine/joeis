package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntToLongFunction;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * Products of unit binomial factors with a specified weight at every degree.
 * @author Gregory Morse
 */
public class WeightedBinomialProductSequence extends EulerTransform {

  /**
   * Define the product of (1+x^k)^weight(k) or (1-x^k)^(-weight(k)).
   * @param weight power at degree k
   * @param plus true for the plus-sign factors
   */
  protected WeightedBinomialProductSequence(final IntToLongFunction weight, final boolean plus) {
    super(new LambdaSequence(1, k -> Z.valueOf(weight.applyAsLong(Math.toIntExact(k))
      - (plus && (k & 1) == 0 ? weight.applyAsLong(Math.toIntExact(k / 2)) : 0))), 1);
  }

  /** Weight of an unordered factor pair with unit factors allowed. */
  protected enum PairWeight { SMALLER, LARGER, PRODUCT }

  /**
   * Sum the specified weight across all unordered factor pairs.
   * @param n product
   * @param kind choice of weight
   * @return the sum
   */
  protected static long pairSum(final int n, final PairWeight kind) {
    long sum = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int j = d.intValueExact();
      final int k = n / j;
      if (j <= k) {
        switch (kind) {
          case SMALLER:
            sum += j;
            break;
          case LARGER:
            sum += k;
            break;
          default:
            sum += n;
            break;
        }
      }
    }
    return sum;
  }

  /**
   * Count unordered factorizations into three factors, all greater than one.
   * @param n product
   * @return the count
   */
  protected static long triples(final int n) {
    final int[] divisors = Arrays.stream(Jaguar.factor(n).divisorsSorted()).mapToInt(Z::intValueExact).toArray();
    long count = 0;
    for (int i = 1; i < divisors.length; ++i) {
      final int a = divisors[i];
      final int remaining = n / a;
      if ((long) a * a > remaining) {
        break;
      }
      for (int j = i; j < divisors.length; ++j) {
        final int b = divisors[j];
        if ((long) b * b > remaining) {
          break;
        }
        if (remaining % b == 0) {
          ++count;
        }
      }
    }
    return count;
  }
}
