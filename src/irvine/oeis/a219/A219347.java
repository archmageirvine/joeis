package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A219347 Number of partitions of n into distinct parts with smallest possible largest part.
 * @author Gregory Morse
 */
public class A219347 extends Sequence0 {

  private long mN = -1;
  private long mMax = 0;
  private long mSum = 0;

  @Override
  public Z next() {
    if (++mN > mSum) {
      mSum += ++mMax;
    }
    // Complement in {1, ..., mMax}. The omitted parts sum to less than mMax.
    return Functions.DISTINCT_PARTITIONS.z(mSum - mN);
  }
}
