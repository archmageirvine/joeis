package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A363550 Number of partitions of [n] having exactly one parity change within the partition.
 * @author Gregory Morse
 */
public class A363550 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN < 2) {
      return Z.ZERO;
    }
    return Functions.BELL.z(mN / 2).add((mN & 1) == 0 ? Functions.BELL.z(mN / 2 - 1) : Z.ZERO);
  }
}
