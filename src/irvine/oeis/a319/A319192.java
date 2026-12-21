package irvine.oeis.a319;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a215.A215366;

/**
 * A319192 Irregular triangle where T(n,k) is the coefficient of p(y) in n! * Sum_{i1 &lt; ... &lt; in} (x_i1 * ... * x_in), where p is power-sum symmetric functions and y is the integer partition with Heinz number A215366(n,k).
 * @author Gregory Morse
 */
public class A319192 extends A215366 {

  /** Construct the sequence. */
  public A319192() {
    super(1);
  }

  @Override
  protected Z entry(final int n, final int[] p, final Z h) {
    final Z count = IntegerPartition.permCount(p);
    return ((n - p.length) & 1) == 0 ? count : count.negate();
  }
}
