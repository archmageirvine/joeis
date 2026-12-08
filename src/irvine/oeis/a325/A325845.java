package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransform;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A325845 First term of n-th difference sequence of round((k*e)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325845 extends BinomialTransform {

  /** Construct the sequence. */
  public A325845() {
    super(1, new LambdaSequence(0, n -> BinomialTransformTerms.nearest(CR.E.multiply(n))), 0, true);
    super.next();
  }
}
