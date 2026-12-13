package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.DivisorCountCache;
import irvine.oeis.Sequence1;

/**
 * A333948 Number of integer-sided triangles with perimeter n whose side lengths have the same number of divisors.
 * @author Gregory Morse
 */
public class A333948 extends Sequence1 {

  private final DivisorCountCache mTau = new DivisorCountCache();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (int a = 1; a <= mN / 3; ++a) {
      for (int b = a; b <= (mN - a) / 2; ++b) {
        final int c = mN - a - b;
        if (a + b > c && mTau.count(a) == mTau.count(b) && mTau.count(b) == mTau.count(c)) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
