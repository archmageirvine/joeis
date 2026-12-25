package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A325514 Heinz number of row n of the triangle of partition numbers A008284.
 * @author Gregory Morse
 */
public class A325514 extends Sequence0 {

  private final A008284 mTable = new A008284();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.TWO;
    }
    Z result = Z.ONE;
    for (long k = 1; k <= mN; ++k) {
      result = result.multiply(Functions.PRIME.z(mTable.get(mN, k)));
    }
    return result;
  }
}
