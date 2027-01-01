package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A097983 Largest partition number not exceeding 10^n.
 * @author Gregory Morse
 */
public class A097983 extends Sequence1 {

  private int mK;
  private Z mLimit = Z.ONE;

  @Override
  public Z next() {
    mLimit = mLimit.multiply(10);
    while (Functions.PARTITIONS.z(mK + 1).compareTo(mLimit) <= 0) {
      ++mK;
    }
    return Functions.PARTITIONS.z(mK);
  }
}
