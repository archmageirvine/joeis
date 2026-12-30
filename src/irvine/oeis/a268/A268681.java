package irvine.oeis.a268;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a110.A110493;

/**
 * A268681 Sum of unique squarefree numbers in first n rows of Pascal's triangle.
 * @author Gregory Morse
 */
public class A268681 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mSum = Z.ZERO;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    for (int k = 0; k <= mN / 2; ++k) {
      if (A110493.squareDivisor(mN, k, false) == 0) {
        final Z t = Binomial.binomial(mN, k);
        if (mSeen.add(t)) {
          mSum = mSum.add(t);
        }
      }
    }
    return mSum;
  }
}
