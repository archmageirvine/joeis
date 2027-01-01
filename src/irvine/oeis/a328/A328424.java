package irvine.oeis.a328;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328424 a(1) = 1; a(n) = Sum_{d|n, d &lt; n} p(n/d) * a(d), where p = A000041 (partition numbers).
 * @author Gregory Morse
 */
public class A328424 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size() + 1;
    Z sum = n == 1 ? Z.ONE : Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValueExact();
      if (k < n) {
        sum = sum.add(mTerms.get(k - 1).multiply(Functions.PARTITIONS.z(n / k)));
      }
    }
    mTerms.add(sum);
    return sum;
  }
}
