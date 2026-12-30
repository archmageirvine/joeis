package irvine.oeis.a324;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A324008 Decimal expansion of the sum of reciprocals of the products of k consecutive Fibonacci numbers, k&gt;0.
 * @author Gregory Morse
 */
public class A324008 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A324008() {
    super(1, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Sum all intervals starting at k by S(k) = (1 + S(k+1))/F(k).
        // F(k+2) >= 2 F(k); the guard bits cover accumulated roundoff.
        final int bits = Math.max(0, -precision) + 40;
        final Z unit = Z.ONE.shiftLeft(bits);
        Z sum = Z.ZERO;
        Z s = Z.ZERO;
        int k = 2 * bits;
        Z f = Functions.FIBONACCI.z(k);
        Z g = Functions.FIBONACCI.z(k + 1);
        while (k-- > 0) {
          s = unit.add(s).divide(f);
          sum = sum.add(s);
          final Z prev = g.subtract(f);
          g = f;
          f = prev;
        }
        return scale(sum, -bits - precision);
      }
    });
  }
}
