package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319055 Maximum product of an integer partition of n with relatively prime parts.
 * @author Gregory Morse
 */
public class A319055 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return IntegerPartition.iterate(++mN, Z.ZERO, (best, p) -> Functions.GCD.i(p) == 1 ? best.max(Functions.PRODUCT.z(p)) : best);
  }
}
