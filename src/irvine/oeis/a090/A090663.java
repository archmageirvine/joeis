package irvine.oeis.a090;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A090663 Second term in continued fraction for the n-th root of n.
 * @author Gregory Morse
 */
public class A090663 extends LambdaSequence {

  /** Construct the sequence. */
  public A090663() {
    super(2, n -> new CertifiedContinuedFractionSequence(1, CR.valueOf(n).pow(CR.ONE.divide(n))).skip(1).next());
  }
}
