package irvine.oeis.a161;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.PartDivisorPartitions;
import irvine.oeis.Sequence1;

/**
 * A161148 Number of partitions of n such that each term of the partition is a squared divisor of n.
 * @author Gregory Morse
 */
public class A161148 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Z[] counts = new Z[++mN + 1];
    Arrays.fill(counts, Z.ONE); // The part 1 is always allowed.
    for (final Z divisor : Jaguar.factor(mN).divisorsSorted()) {
      final int d = divisor.intValueExact();
      if (d > mN / d) {
        break;
      }
      if (d > 1) {
        PartDivisorPartitions.addUnrestricted(counts, d * d);
      }
    }
    return counts[mN];
  }
}
