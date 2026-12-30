package irvine.oeis.a117;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A117532 a(n) = smallest positive integer not occurring earlier in the sequence such that Sum_{k=1..n} a(k) is coprime to n.
 * @author Gregory Morse
 */
public class A117532 extends Sequence1 {

  private final HashSet<Long> mUsed = new HashSet<>();
  private long mLeast = 1;
  private long mN = 0;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    ++mN;
    while (mUsed.remove(mLeast)) {
      ++mLeast;
    }
    long k = mLeast;
    while (mUsed.contains(k) || !mSum.add(k).gcd(Z.valueOf(mN)).isOne()) {
      ++k;
    }
    mUsed.add(k);
    mSum = mSum.add(k);
    return Z.valueOf(k);
  }
}
