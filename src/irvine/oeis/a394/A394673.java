package irvine.oeis.a394;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a333.A333926;

/**
 * A394673 Irregular triangle T(n, k), n &gt; 0, k = 1..A282446(n), read by rows; the n-th row lists the recursive divisors of n (as defined in A282446).
 * @author Gregory Morse
 */
public class A394673 extends Sequence1 {

  private long mN = 0;
  private Z[] mDivisors = new Z[0];
  private int mIndex = 0;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == mDivisors.length) {
        mDivisors = Jaguar.factor(++mN).divisorsSorted();
        mIndex = 0;
      }
      final Z d = mDivisors[mIndex++];
      if (A333926.isRecursiveDivisor(mN, d.longValueExact())) {
        return d;
      }
    }
  }
}
