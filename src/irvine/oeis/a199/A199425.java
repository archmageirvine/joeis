package irvine.oeis.a199;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A199425 Number of distinct primes in rows 0 through n of the triangle in A199333.
 * @author Gregory Morse
 */
public class A199425 extends Sequence0 {

  private final A199333 mTriangle = new A199333();
  private final Set<Z> mSeen = new HashSet<>();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    for (int k = 0; k <= mN; ++k) {
      final Z t = mTriangle.next();
      if (!t.equals(Z.ONE)) {
        mSeen.add(t);
      }
    }
    return Z.valueOf(mSeen.size());
  }
}
