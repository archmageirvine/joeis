package irvine.oeis.a309;

import irvine.factor.factor.Jaguar;
import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A309528 The number of non-equivalent distinguishing colorings of the cycle on n vertices with at most k colors (k&gt;=1). The cycle graph is defined for n&gt;=3; extended to n=1,2 using the closed form. Square array read by descending antidiagonals: the rows are indexed by n, the number of vertices of the cycle and the columns are indexed by k, the number of permissible colors.
 * @author Gregory Morse
 */
public class A309528 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A309528() {
    super(1, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        final Z colors = Z.valueOf(k);
        Z rot = Z.ZERO;
        Z ref = Z.ZERO;
        for (final Z d : Jaguar.factor(n).divisors()) {
          final long j = d.longValueExact();
          final int weight = Functions.MOBIUS.i(n / j);
          rot = rot.add(colors.pow(j).multiply(weight));
          final Z symmetric = (j & 1) == 1 ? colors.pow((j + 1) / 2).multiply2() : colors.pow(j / 2).multiply(colors.add(1));
          ref = ref.add(symmetric.multiply(weight));
        }
        return rot.multiply2().subtract(ref.multiply(n)).divide(4L * n);
      }
    });
  }
}
