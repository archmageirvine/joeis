package irvine.oeis.a192;

import irvine.math.cr.CR;
import irvine.math.cr.ZPolynomialFunction;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A192181 Continued fraction expansion of the smallest real root of x^7-7x+3.
 * @author Gregory Morse
 */
public class A192181 extends CertifiedContinuedFractionSequence {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A192181() {
    super(0, new ZPolynomialFunction(Polynomial.create(3, -7, 0, 0, 0, 0, 0, 1)).inverseMonotone(CR.valueOf(-2), CR.NEG_ONE).execute(CR.ZERO).add(2));
  }

  @Override
  public Z next() {
    // Translating the root into the positive reals changes only its integer part.
    if (mFirst) {
      mFirst = false;
      return super.next().subtract(2);
    }
    return super.next();
  }
}
