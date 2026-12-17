package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntToLongFunction;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Partitions into distinct block sizes, with a weight for each size (EFJ or EFK).
 * @author Gregory Morse
 */
public class DistinctBlockSizes extends Sequence0 {

  private final boolean mLabeled;
  private final IntToLongFunction mWeight;
  private final List<Z> mTerms = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();

  /**
   * Construct the transform.
   * @param labeled whether to label the elements
   * @param weight number of choices for a block of the given size
   */
  protected DistinctBlockSizes(final boolean labeled, final IntToLongFunction weight) {
    mLabeled = labeled;
    mWeight = weight;
  }

  // Coefficient of x F'/F for F = product (1 + w(k) x^k / k!), omitting factorials in the unlabeled case.
  private Z logCoeff(final int n) {
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      if (n % k == 0) {
        final int m = n / k;
        Z t = Z.valueOf(mWeight.applyAsLong(k)).pow(m).multiply(k);
        if (mLabeled) {
          for (int j = n; j > k; j -= k) {
            t = t.multiply(Binomial.binomial(j, k));
          }
        }
        sum = (m & 1) == 0 ? sum.subtract(t) : sum.add(t);
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    if (n == 0) {
      mLog.add(Z.ZERO);
      mTerms.add(Z.ONE);
      return Z.ONE;
    }
    mLog.add(logCoeff(n));
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final Z t = mLog.get(k).multiply(mTerms.get(n - k));
      sum = sum.add(mLabeled ? t.multiply(Binomial.binomial(n, k)) : t);
    }
    final Z result = sum.divide(n);
    mTerms.add(result);
    return result;
  }
}
