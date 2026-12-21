package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a215.A215366;

/**
 * A319182 Irregular triangle where T(n,k) is the number of set partitions of {1,...,n} with block-sizes given by the integer partition with Heinz number A215366(n,k).
 * @author Gregory Morse
 */
public class A319182 extends A215366 {

  /** Construct the sequence. */
  public A319182() {
    super(1);
  }

  @Override
  protected Z entry(final int n, final int[] p, final Z h) {
    Z count = IntegerPartition.permCount(p);
    for (final int k : p) {
      count = count.divide(Functions.FACTORIAL.z(k - 1));
    }
    return count;
  }
}
