package irvine.oeis.a335;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A335563 Decimal expansion of the real part of the complex root of cos(x + i*y) = x - i*y with least x &gt; 0 and y &gt; 0.
 * @author Gregory Morse
 */
public class A335563 extends DecimalExpansionSequence {

  protected A335563(final int offset, final double lo, final double hi, final boolean imaginary) {
    super(offset, root(lo, hi, imaginary));
  }

  private static CR root(final double lo, final double hi, final boolean imaginary) {
    // cosh(y) = x/cos(x), |sin(x)| = y/sinh(y) in either case.
    final CR real = new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        final CR c = x.divide(x.cos());
        final CR s = c.square().subtract(1).sqrt();
        return x.sin().abs().subtract(c.add(s).log().divide(s));
      }
    }.inverseMonotone(CR.valueOf(lo), CR.valueOf(hi)).execute(CR.ZERO);
    if (!imaginary) {
      return real;
    }
    final CR c = real.divide(real.cos());
    return c.add(c.square().subtract(1).sqrt()).log();
  }

  /** Construct the sequence. */
  public A335563() {
    this(0, 0.9, 1, false);
  }
}
