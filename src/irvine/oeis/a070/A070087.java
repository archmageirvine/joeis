package irvine.oeis.a070;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A070087 Numbers k such that P(k) &gt; P(k+1), where P(k) = A006530(k) is the largest prime factor of k.
 * @author Sean A. Irvine
 */
public class A070087 extends Sequence1 {

  private long mN = 2;

  @Override
  public Z next() {
    while (true) {
      if (Functions.GPF.z(++mN).compareTo(Functions.GPF.z(mN + 1)) > 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
