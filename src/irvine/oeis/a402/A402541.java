package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402541 Prime-sum-complete numbers: integers k &gt; 1 such that every prime &lt;= A001414(k) is the sum of a submultiset of the prime factors of k.
 * @author Sean A. Irvine
 */
public class A402541 extends Sequence1 {

  private Z mA = null;

  private Z compute(final Z k) {
    final FactorSequence fs = Jaguar.factor(k);
    final Z t = fs.sopfr();

    // Construct all attainable sums
    Set<Z> sums = new HashSet<>();
    sums.add(Z.ZERO);
    for (final Z q : fs.toZArray()) {
      final int e = fs.getExponent(q);
      final Set<Z> next = new HashSet<>();
      for (final Z s : sums) {
        for (int j = 0; j <= e; ++j) {
          next.add(s.add(q.multiply(j)));
        }
      }
      sums = next;
    }

    // Find the smallest prime not among the attainable sums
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
      return Z.TWO;
    }
    while (true) {
      mA = mA.divide(6).add(1).multiply(6);
      final Z result = compute(mA);
      if (result != null) {
        return result;
      }
    }
  }
}
