package irvine.oeis.a350;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A350150 a(1)=1; thereafter a(n+1) is the smallest unused number k such that d(k) and d(a(n)) are coprime, where d is the divisor counting function A000005.
 * @author Gregory Morse
 */
public class A350150 extends Sequence1 {

  private final Set<Long> mUsed = new HashSet<>();
  private long mLeast = 1;
  private long mRoot = 1;
  private long mTau = 1;

  @Override
  public Z next() {
    // When the previous divisor count is even, only squares can qualify.
    final boolean square = (mTau & 1) == 0;
    long j = square ? mRoot : mLeast;
    while (true) {
      final long k = square ? Math.multiplyExact(j, j) : j;
      if (!mUsed.contains(k)) {
        final long d = Functions.TAU.l(k);
        if (Functions.GCD.l(d, mTau) == 1) {
          mUsed.add(k);
          mTau = d;
          while (mUsed.contains(mLeast)) {
            ++mLeast;
          }
          while (mUsed.contains(Math.multiplyExact(mRoot, mRoot))) {
            ++mRoot;
          }
          return Z.valueOf(k);
        }
      }
      ++j;
    }
  }
}
