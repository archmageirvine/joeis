package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A174263 Numerator of the n-th term of the inverse Binomial Transform of the Bernoulli sequence prefixed with 0.
 * @author Gregory Morse
 */
public class A174263 extends LambdaSequence {

  /** Construct the sequence. */
  public A174263() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> k == 0 ? Q.ZERO : Functions.BERNOULLI.q(k - 1)).num());
  }
}
