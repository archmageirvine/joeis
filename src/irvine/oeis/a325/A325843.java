package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransform;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A325843 First term of n-th difference sequence of (round(k*sqrt(6))), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325843 extends BinomialTransform {

  /** Construct the sequence. */
  public A325843() {
    super(1, new LambdaSequence(0, n -> BinomialTransformTerms.nearest(CR.valueOf(6).sqrt().multiply(n))), 0, true);
    super.next();
  }
}
