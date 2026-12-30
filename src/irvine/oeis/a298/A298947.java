package irvine.oeis.a298;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A298947 Number of integer partitions y of n such that exactly one permutation of y is a Lyndon word.
 * @author Gregory Morse
 */
public class A298947 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    // At least three distinct parts give at least two primitive cyclic
    // orders of their runs. With two parts the possible multiplicities
    // are (1, m) or (2, 2): otherwise splitting both runs also works.
    ++mN;
    long count = 1 + (mN - 1) / 2;
    if ((mN & 1) == 0) {
      count += (mN / 2 - 1) / 2;
    }
    for (long m = 2; m < mN; ++m) {
      count += (mN - 1) / m;
      if (mN % (m + 1) == 0) {
        --count;
      }
    }
    return Z.valueOf(count);
  }
}
