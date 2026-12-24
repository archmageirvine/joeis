package irvine.oeis.a074;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a060.A060681;

/**
 * A074844 Numbers m such that the largest difference between consecutive divisors of m is equal to the sum of divisors of m other than 1 and m.
 * @author Sean A. Irvine
 */
public class A074844 extends A060681 {

  @Override
  public Z next() {
    while (true) {
      if (super.next().equals(Functions.ALIQUOT.z(mN).subtract(1))) {
        return Z.valueOf(mN);
      }
    }
  }
}
