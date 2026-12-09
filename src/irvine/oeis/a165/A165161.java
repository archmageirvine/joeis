package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A165161 Numerator of the n-th term in the first differences of the binomial transform of the "original" Bernoulli numbers.
 * numbers.
 * @author Gregory Morse
 */
public class A165161 extends LambdaSequence {

  /** Construct the sequence. */
  public A165161() {
    super(0, n -> BinomialTransformTerms.rational(n + 1, false, k -> k == 1 ? Q.HALF : Functions.BERNOULLI.q(k)).subtract(BinomialTransformTerms.rational(n, false, k -> k == 1 ? Q.HALF : Functions.BERNOULLI.q(k))).num());
  }
}
