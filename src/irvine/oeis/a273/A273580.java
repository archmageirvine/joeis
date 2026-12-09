package irvine.oeis.a273;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A273580 Decimal expansion of the infinite nested radical sqrt(F_0 + sqrt(F_1 + sqrt(F_3 + ...))), where F_k are the Fermat numbers A000215.
 * the Fermat numbers A000215.
 * @author Gregory Morse
 */
public class A273580 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A273580() {
    super(new NestedRadical(k -> CR.ONE.add(tailTerm(k - 1))).multiply(CR.TWO.sqrt()));
  }

  private static CR tailTerm(final int k) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        // The dyadic term is smaller than the requested unit whenever
        // its exponent exceeds the precision of the approximation.
        return k >= 31 || (1 << k) > -(long) precision ? Z.ZERO : Z.ONE.shiftLeft(-precision - (1 << k));
      }
    };
  }
}
