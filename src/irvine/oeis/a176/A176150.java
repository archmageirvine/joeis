package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A176150 Numerators of the inverse binomial transform of a shuffled sequence of "original" Bernoulli and Bernoulli numbers.
 * numbers.
 * @author Gregory Morse
 */
public class A176150 extends LambdaSequence {

  /** Construct the sequence. */
  public A176150() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> (k & 1) == 0 ? (k / 2 == 1 ? Q.HALF : Functions.BERNOULLI.q(k / 2)) : Functions.BERNOULLI.q(k / 2)).num());
  }
}
