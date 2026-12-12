package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a007.A007623;

/**
 * A060130 Number of nonzero digits in factorial base representation (A007623) of n; minimum number of transpositions needed to compose each permutation in the lists A060117 &amp; A060118.
 * @author Sean A. Irvine
 */
public class A060130 extends A007623 {

  @Override
  public Z a(final Z n) {
    long count = 0;
    for (final Z digit : ZUtils.factorialBaseList(n)) {
      if (!digit.isZero()) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }
}
