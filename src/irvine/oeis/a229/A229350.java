package irvine.oeis.a229;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;

/**
 * A229350 Decimal expansion of continued fraction [x(1),x(2),x(3),...], where x(n) = F(n+1)/F(n), where F = A000045 (Fibonacci numbers).
 * @author Gregory Morse
 */
public class A229350 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A229350() {
    super(value(true));
  }

  static CR value(final boolean fibonacci) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        // Each partial quotient is at least 1, so the denominators grow
        // at least as fast as Fibonacci numbers. Two steps double them.
        final int m = Math.max(0, -precision) + 6;
        Z p = Z.ONE;
        Z q = Z.ZERO;
        Z b = fibonacci ? Functions.FIBONACCI.z(m + 1) : Z.valueOf(m + 1);
        for (int k = m; k > 0; --k) {
          final Z a = fibonacci ? Functions.FIBONACCI.z(k) : Z.valueOf(k);
          final Z t = p.multiply(b).add(q.multiply(a));
          q = p.multiply(a);
          p = t;
          b = a;
        }
        final Z den = q.shiftLeft(Math.max(0, precision));
        return p.shiftLeft(Math.max(0, -precision)).add(den.divide2()).divide(den);
      }
    };
  }
}
