package irvine.oeis.a122;

import irvine.factor.factor.Jaguar;
import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A122934 Triangle T(n,k) = number of partitions of n into k parts, with each part size divisible by the next.
 * @author Gregory Morse
 */
public class A122934 extends LambdaTable {

  /** Construct the sequence. */
  public A122934() {
    super(1, 1, n -> new Integer[] {1, n}, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (k == 1) {
          return Z.ONE;
        }
        Z sum = Z.ZERO;
        for (final Z d : Jaguar.factor(n).divisors()) {
          if (d.compareTo(k) >= 0) {
            sum = sum.add(get(d.intValue() - 1, k - 1));
          }
        }
        return sum;
      }
    }::get);
  }
}
