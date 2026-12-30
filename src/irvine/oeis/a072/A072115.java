package irvine.oeis.a072;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.a069.A069857;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A072115 Continued fraction expansion of abs(C) where C=-0.2959050055752...is the real negative solution to zeta(x)=x.
 * @author Gregory Morse
 */
public class A072115 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A072115() {
    super(0, new CR() {
      private final CR mRoot = new A069857().getCR();

      @Override
      protected Z approximate(final int precision) {
        // Computing mRoot.getApprox(-384) takes about a minute. Cache that
        // approximation, not the partial quotients. Recompute with -Djoeis.zeta.recompute=true.
        if (precision >= -384 && !Boolean.getBoolean("joeis.zeta.recompute")) {
          return scale(new Z("11659250863218723197946869580963689657291506479994642833541718180423645886576140190694572867949265241055573279514403"), -384 - precision);
        }
        return mRoot.getApprox(precision);
      }
    });
  }
}
