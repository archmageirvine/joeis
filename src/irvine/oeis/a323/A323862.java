package irvine.oeis.a323;

import irvine.factor.factor.Jaguar;
import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A323862 Table read by antidiagonals where A(n,k) is the number of n X k binary arrays in which both the sequence of rows and the sequence of columns are (independently) aperiodic.
 * @author Gregory Morse
 */
public class A323862 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A323862() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        Z sum = Z.ZERO;
        for (final Z d : Jaguar.factor(n).divisors()) {
          final int u = Functions.MOBIUS.i(d);
          if (u != 0) {
            for (final Z e : Jaguar.factor(k).divisors()) {
              final int v = Functions.MOBIUS.i(e);
              if (v != 0) {
                sum = sum.add(Z.ONE.shiftLeft((long) (n / d.intValueExact()) * (k / e.intValueExact())).multiply(u * v));
              }
            }
          }
        }
        return sum;
      }
    });
  }
}
