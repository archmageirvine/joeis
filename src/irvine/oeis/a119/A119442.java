package irvine.oeis.a119;

import irvine.math.MemoryFunctionInt3;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;
import java.util.function.BiFunction;

/**
 * A119442 Triangle read by rows: T(n,k) is the sum over partitions of n into k parts of the product of p(j) over the parts j, counting repetitions, where p(j) = A000041(j).
 * @author Gregory Morse
 */
public class A119442 extends LambdaTriangle {

  private static BiFunction<Integer, Integer, Z> weights() {
    final MemoryFunctionInt3<Z> weight = new MemoryFunctionInt3<Z>() {
      @Override
      protected Z compute(final int n, final int k, final int m) {
        if (n == 0) {
          return k == 0 ? Z.ONE : Z.ZERO;
        }
        if (k == 0 || k > n || m == 0) {
          return Z.ZERO;
        }
        if (m > n) {
          return get(n, k, n);
        }
        return get(n, k, m - 1).add(Functions.PARTITIONS.z(m).multiply(get(n - m, k - 1, m)));
      }
    };
    return (n, k) -> weight.get(n, k, n);
  }

  /** Construct the sequence. */
  public A119442() {
    super(0, 1, 1, weights());
  }
}
