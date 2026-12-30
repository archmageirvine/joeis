package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A334305 a(n) is the number of partitions of n of the form [k,k,b(1),b(2),...], where k&gt;=b(1)&gt;b(2)&gt;...&gt;=2.
 * @author Gregory Morse
 */
public class A334305 extends Sequence0 {

  private int mN = -1;
  private Z mA = Z.ZERO;

  @Override
  public Z next() {
    // a(n) + a(n-1) counts partitions of n+3 into odd parts greater than 1.
    if (++mN >= 4) {
      mA = Functions.DISTINCT_PARTITIONS.z(mN + 3).subtract(Functions.DISTINCT_PARTITIONS.z(mN + 2)).subtract(mA);
    }
    return mA;
  }
}
