package irvine.oeis.a051;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.MemoryFunction;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A051026 Number of primitive subsequences of {1, 2, ..., n}.
 * @author Sean A. Irvine
 */
public class A051026 extends Sequence0 {

  // After Alois P. Heinz

  private final Fast mPrime = new Fast();

  private final MemoryFunction<TreeSet<Integer>, Z> mS = new MemoryFunction<>() {
    @Override
    protected Z compute(final TreeSet<Integer> set) {
      if (set.isEmpty()) {
        return Z.ONE;
      }
      final Integer m = set.last();
      final TreeSet<Integer> s1 = new TreeSet<>(set);
      s1.remove(m);
      final Z res = getValue(s1);
      final TreeSet<Integer> s2 = new TreeSet<>(set); // copy safety for caching
      for (final Z d : Jaguar.factor(m).divisors()) {
        s2.remove(d.intValueExact());
      }
      return res.add(getValue(s2));
    }
  };

  private Z bb(final int n) {
    final TreeSet<Integer> set = new TreeSet<>();
    for (int k = 2; k < n; ++k) {
      if (n % k != 0) {
        set.add(k);
      }
    }
    return mS.getValue(set);
  }

  private Z mCount = Z.ONE;
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN > 0) {
      mCount = mPrime.isPrime(mN) ? mCount.multiply2().subtract(1) : mCount.add(bb(mN));
    }
    return mCount;
  }
}
