package irvine.oeis.a197;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A197707 G.f.: A(x) = 1 + Sum_{n&gt;=1} x^(n^2) * ((1-x)^n + 1/(1-x)^n).
 * @author Gregory Morse
 */
public class A197707 extends Sequence0 {

  private final List<Z> mReciprocals = new ArrayList<>();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final long next = mReciprocals.size() + 1L;
    if (mN == next * next) {
      mReciprocals.add(Z.ONE);
    }
    Z total = Z.ZERO;
    for (int k = 1; k <= mReciprocals.size(); ++k) {
      final long j = mN - (long) k * k;
      final Z reciprocal = mReciprocals.get(k - 1);
      total = total.add(reciprocal);
      if (j <= k) {
        final Z binomial = Binomial.binomial(k, j);
        total = (j & 1) == 0 ? total.add(binomial) : total.subtract(binomial);
      }
      mReciprocals.set(k - 1, reciprocal.multiply(k + j).divide(j + 1));
    }
    return total;
  }
}
