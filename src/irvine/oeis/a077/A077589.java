package irvine.oeis.a077;

import irvine.math.cc.CC;
import irvine.math.cc.LambertW;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A077589 Decimal expansion of real part of the infinite power tower of i.
 * @author Gregory Morse
 */
public class A077589 extends DecimalExpansionSequence {

  protected A077589(final boolean imaginary) {
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // The fixed point is 2i W(-i Pi/2) / Pi on the principal branch.
        final CC w = LambertW.lambertW(new CC(CR.ZERO, CR.PI.divide(-2)), 0, precision - 8);
        return (imaginary ? w.re() : w.im().negate()).multiply(2).divide(CR.PI).getApprox(precision);
      }
    });
  }

  /** Construct the sequence. */
  public A077589() {
    this(false);
  }
}
