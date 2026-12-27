package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A194955 Slowest increasing sequence of primes such that a(1)=2, a(n)-a(n-1) is a multiple of A000120(a(n-1)).
 * @author Gregory Morse
 */
public class A194955 extends Sequence1 {

  private Z mP = null;

  @Override
  public Z next() {
    if (mP == null) {
      mP = Z.TWO;
    } else {
      final int step = mP.bitCount();
      do {
        mP = mP.add(step);
      } while (!mP.isProbablePrime());
    }
    return mP;
  }
}
