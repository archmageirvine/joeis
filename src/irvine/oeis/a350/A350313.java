package irvine.oeis.a350;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A350313 The Redstone permutation: a(1) = 2, a(2) = 1, otherwise the smallest number not occurring earlier which is strongly prime to n.
 * @author Gregory Morse
 */
public class A350313 extends Sequence1 {

  private final Set<Long> mUsed = new HashSet<>();
  private long mLeast = 1;
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long k;
    if (mN <= 2) {
      k = 3 - mN;
    } else {
      k = mLeast;
      while (mUsed.contains(k) || !StrongCoprimeStatistics.isStrongCoprime(mN, k)) {
        ++k;
      }
    }
    mUsed.add(k);
    while (mUsed.remove(mLeast)) {
      ++mLeast;
    }
    return Z.valueOf(k);
  }
}
