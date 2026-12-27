package irvine.oeis.a369;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A369340 Number of partitions of n into squares not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369340 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int limit = Functions.SQRT.i(++mN);
    final Z[] p = new Z[mN + 1];
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    for (int k = 1; k * k <= limit; ++k) {
      for (int i = k * k; i <= mN; ++i) {
        p[i] = p[i].add(p[i - k * k]);
      }
    }
    return p[mN];
  }
}
