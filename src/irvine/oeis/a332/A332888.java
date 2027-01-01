package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A332888 a(n) = number of strict partition numbers that divide the n-th strict partition number.
 * @author Gregory Morse
 */
public class A332888 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z p = Functions.DISTINCT_PARTITIONS.z(++mN);
    long count = 1;
    for (int k = 1; k <= mN; ++k) {
      if (!Functions.DISTINCT_PARTITIONS.z(k).equals(Functions.DISTINCT_PARTITIONS.z(k - 1)) && p.mod(Functions.DISTINCT_PARTITIONS.z(k)).isZero()) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
