package irvine.oeis.a141;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a006.A006720;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.Triangle;

/**
 * A141604 Triangle, read by rows, T(n,k) = round(A006720(n)/(A006720(n-k)*A006720(k))).
 * @author Gregory Morse
 */
public class A141604 extends Triangle {

  private final MemorySequence mSomos = MemorySequence.cachedSequence(new A006720());

  @Override
  protected Z compute(final int n, final int k) {
    return new Q(mSomos.a(n), mSomos.a(k).multiply(mSomos.a(n - k))).round();
  }
}
