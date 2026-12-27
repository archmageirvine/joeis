package irvine.oeis.a213;

import java.util.ArrayList;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A213180 Sum over all partitions lambda of n of Sum_{p:lambda} p^m(p,lambda), where m(p,lambda) is the multiplicity of part p in lambda.
 * @author Gregory Morse
 */
public class A213180 extends Sequence0 {

  private final ArrayList<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z sum = Z.ZERO;
    if (n > 0) {
      // Divide the marked generating series by the partition series.
      // Part k contributes (1-x^k) * sum_{m>=1} k^m x^(km).
      for (final Z k : Jaguar.factor(n).divisors()) {
        final int m = n / k.intValueExact();
        sum = sum.add(m == 1 ? k : k.pow(m - 1).multiply(k.subtract(1)));
      }
      for (int j = 1; ; ++j) {
        final long i = n - j * (3L * j - 1) / 2;
        if (i < 0) {
          break;
        }
        final Z t = mTerms.get((int) i).add(i >= j ? mTerms.get((int) i - j) : Z.ZERO);
        sum = (j & 1) == 1 ? sum.add(t) : sum.subtract(t);
      }
    }
    mTerms.add(sum);
    return sum;
  }
}
