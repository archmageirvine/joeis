package irvine.oeis.a090;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A090664 a(n) = n-th term of the continued fraction for the n-th root of n.
 * @author Gregory Morse
 */
public class A090664 extends LambdaSequence {

  /** Construct the sequence. */
  public A090664() {
    super(2, n -> new CertifiedContinuedFractionSequence(1, CR.valueOf(n).pow(CR.ONE.divide(n))).skip(n - 1).next());
  }
}
