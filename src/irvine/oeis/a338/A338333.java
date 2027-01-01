package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A338333 Number of relatively prime 3-part strict integer partitions of n with no 1's.
 * @author Gregory Morse
 */
public class A338333 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (int i = 2; 3 * i <= mN; ++i) {
      for (int j = i + 1; 2 * j < mN - i; ++j) {
        if (Functions.GCD.i(mN, Functions.GCD.i(i, j)) == 1) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
