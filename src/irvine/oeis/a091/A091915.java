package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A091915 Maximum of even products of partitions of n.
 * @author Gregory Morse
 */
public class A091915 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return IntegerPartition.iterate(++mN, Z.ZERO, (best, p) -> {
      final Z product = Functions.PRODUCT.z(p);
      return product.isEven() ? best.max(product) : best;
    });
  }
}
