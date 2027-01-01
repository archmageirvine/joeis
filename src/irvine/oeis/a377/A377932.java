package irvine.oeis.a377;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A377932 a(n) is the denominator of the third convergent of the continued fraction of n^(1/n).
 * @author Gregory Morse
 */
public class A377932 extends LambdaSequence {

  /** Construct the sequence. */
  public A377932() {
    super(2, n -> {
      final CertifiedContinuedFractionSequence cf = new CertifiedContinuedFractionSequence(0, CR.valueOf(n).pow(CR.ONE.divide(n)));
      cf.next(); // The integer part is 1.
      final Z b = cf.next();
      return b.multiply(cf.next()).add(1);
    });
  }
}
