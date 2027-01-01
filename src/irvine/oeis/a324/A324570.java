package irvine.oeis.a324;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A324570 Numbers where the sum of distinct prime indices (A066328) is equal to the number of prime factors counted with multiplicity (A001222).
 * @author Gregory Morse
 */
public class A324570 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private Z mLimit = Z.ZERO;
  private int mPosition = 0;

  private void generate(final Z n, final int first, final int sum, final int omega, final Z limit) {
    if (sum == omega && n.compareTo(mLimit) > 0) {
      mTerms.add(n);
    }
    // Even using only twos, Omega cannot exceed floor(log_2(limit)).
    for (int i = first; sum + i < limit.bitLength(); ++i) {
      final Z p = Functions.PRIME.z(i);
      Z m = n.multiply(p);
      if (m.compareTo(limit) > 0) {
        break;
      }
      for (int k = 1; m.compareTo(limit) <= 0; ++k) {
        generate(m, i + 1, sum + i, omega + k, limit);
        m = m.multiply(p);
      }
    }
  }

  @Override
  public Z next() {
    while (mPosition == mTerms.size()) {
      mTerms.clear();
      mPosition = 0;
      final Z limit = mLimit.isZero() ? Z.ONE : mLimit.multiply2();
      generate(Z.ONE, 1, 0, 0, limit);
      Collections.sort(mTerms);
      mLimit = limit;
    }
    return mTerms.get(mPosition++);
  }
}
