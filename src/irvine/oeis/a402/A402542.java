package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402542 Squarefree prime-sum-complete numbers: squarefree integers k &gt; 1 such that every prime &lt;= A001414(k) is a sum of distinct prime factors of k.
 * @author Sean A. Irvine
 */
public class A402542 extends Sequence1 {

  private Z mA = null;

  private Z compute(final Z k) {
    final FactorSequence fs = Jaguar.factor(k);

    // Require k to be squarefree.
    for (final Z q : fs.toZArray()) {
      if (fs.getExponent(q) > 1) {
        return null;
      }
    }

    // Calculate t = sum of distinct prime factors.
    final Z t = fs.sopfr();

    // Construct all attainable subset sums.
    Set<Z> sums = new HashSet<>();
    sums.add(Z.ZERO);
    for (final Z q : fs.toZArray()) {
      final Set<Z> next = new HashSet<>(sums);
      for (final Z s : sums) {
        next.add(s.add(q));
      }
      sums = next;
    }

    // Find the smallest prime not among the attainable sums.
    Z p = Z.TWO;
    while (p.compareTo(t) <= 0 && sums.contains(p)) {
      p = Functions.NEXT_PRIME.z(p);
    }
    return p.compareTo(t) > 0 ? k : null;
  }

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.TWO;
      return mA;
    }
    if (mA.equals(Z.TWO)) {
      mA = Z.SIX;
      return mA;
    }
    if (mA.equals(Z.SIX)) {
      mA = Z.valueOf(30);
      return mA;
    }
    while (true) {
      mA = mA.divide(66).add(1).multiply(66);
      final Z result = compute(mA);
      if (result != null) {
        return result;
      }
    }
  }
}
