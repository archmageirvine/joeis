package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransform;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A325844 First term of n-th difference sequence of (round(k*phi)), phi = golden ratio = (1+sqrt(5))/2, k &gt;= 0.
 * @author Gregory Morse
 */
public class A325844 extends BinomialTransform {

  /** Construct the sequence. */
  public A325844() {
    super(1, new LambdaSequence(0, n -> BinomialTransformTerms.nearest(CR.PHI.multiply(n))), 0, true);
    super.next();
  }
}
