package irvine.oeis.a400;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A400089 allocated for Mykola Filipchuk.
 * @author Sean A. Irvine
 */
public class A400089 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    Z sum = Z.ONE;
    for (long i = 1; i < mN; ++i) {
      for (long j = i + 1; j <= mN; ++j) {
        if (Predicates.PRIME.is(i + j)) {
          sum = sum.add(Z.ONE.shiftLeft(j - i - 1));
        }
      }
    }
    return sum;
  }
}

