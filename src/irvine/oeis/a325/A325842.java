package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransform;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A325842 First term of n-th difference sequence of (round(k*sqrt(5))), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325842 extends BinomialTransform {

  /** Construct the sequence. */
  public A325842() {
    super(1, new LambdaSequence(0, n -> BinomialTransformTerms.nearest(CR.FIVE.sqrt().multiply(n))), 0, true);
    super.next();
  }
}
