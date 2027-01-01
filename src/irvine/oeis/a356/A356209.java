package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a133.A133388;

/**
 * A356209 a(n) is the position of the latest occurrence of n in A133388.
 * @author Gregory Morse
 */
public class A356209 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    ++mN;
    long k = mN;
    while (A133388.largest(mN * mN + k * k) != mN) {
      --k;
    }
    return Z.valueOf(mN * mN + k * k);
  }
}
