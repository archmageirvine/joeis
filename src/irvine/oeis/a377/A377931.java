package irvine.oeis.a377;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A377931 a(n) is the numerator of the third convergent of the continued fraction of n^(1/n).
 * @author Gregory Morse
 */
public class A377931 extends LambdaSequence {

  /** Construct the sequence. */
  public A377931() {
    super(2, n -> {
      final CertifiedContinuedFractionSequence cf = new CertifiedContinuedFractionSequence(0, CR.valueOf(n).pow(CR.ONE.divide(n)));
      cf.next(); // The integer part is 1.
      final Z b = cf.next();
      return b.add(1).multiply(cf.next()).add(1);
    });
  }
}
