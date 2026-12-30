package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A194954 Slowest increasing sequence of primes such that a(1)=2, a(n)-a(n-1) is multiple of A000120(n-1).
 * @author Gregory Morse
 */
public class A194954 extends Sequence1 {

  private long mN = 0;
  private Z mP = Z.TWO;

  @Override
  public Z next() {
    if (mN != 0) {
      final int step = Long.bitCount(mN);
      do {
        mP = mP.add(step);
      } while (!mP.isProbablePrime());
    }
    ++mN;
    return mP;
  }
}
