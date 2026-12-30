package irvine.oeis.a038;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A038047 Shifts left under transform T where Ta is a EXP-DCONV a.
 * @author Gregory Morse
 */
public class A038047 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    if (n > 0) {
      // Partition n labels into d blocks of size k, with one
      // structure on each block and one on the set of blocks.
      for (final Z dd : Jaguar.factor(n).divisors()) {
        final int d = dd.intValue();
        final int k = n / d;
        final Z partitions = Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(d)).divide(Functions.FACTORIAL.z(k).pow(d));
        sum = sum.add(partitions.multiply(mA.get(d - 1)).multiply(mA.get(k - 1).pow(d)));
      }
    }
    mA.add(sum);
    return sum;
  }
}
