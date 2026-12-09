package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A174276 Denominator of the n-th term of the inverse binomial transform of 1, 1/2, B_4, B_6, B_8,..., where B_i is the Bernoulli number.
 * the Bernoulli number.
 * @author Gregory Morse
 */
public class A174276 extends LambdaSequence {

  /** Construct the sequence. */
  public A174276() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> k == 1 ? Q.HALF : Functions.BERNOULLI.q(2 * Math.max(0, k - 1))).den());
  }
}
