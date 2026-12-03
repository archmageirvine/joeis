package irvine.oeis.a359;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359778 Number of factorizations of n into factors not divisible by p^p for any prime p (terms of A048103).
 * @author Gregory Morse
 */
public class A359778 extends Sequence1 {

  private final Map<Z, Boolean> mAllowed = new HashMap<>();
  private Z mN = Z.ZERO;

  private boolean allowed(final Z n) {
    return mAllowed.computeIfAbsent(n, k -> {
      final FactorSequence f = Jaguar.factor(k);
      for (final Z p : f.toZArray()) {
        if (p.compareTo(Z.valueOf(f.getExponent(p))) <= 0) {
          return false;
        }
      }
      return true;
    });
  }

  private Z count(final Z n, final Z[] divisors, final int first) {
    Z sum = allowed(n) ? Z.ONE : Z.ZERO;
    for (int k = first; k < divisors.length; ++k) {
      final Z d = divisors[k];
      if (d.square().compareTo(n) > 0) {
        break;
      }
      if (n.mod(d).isZero() && allowed(d)) {
        sum = sum.add(count(n.divide(d), divisors, k));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return count(mN, Jaguar.factor(mN).divisorsSorted(), 1);
  }
}
