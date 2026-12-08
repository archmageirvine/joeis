package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A164558 Numerators of the n-th term of the binomial transform of the original Bernoulli numbers.
 * @author Gregory Morse
 */
public class A164558 extends LambdaSequence {

  /** Construct the sequence. */
  public A164558() {
    super(0, n -> BinomialTransformTerms.rational(n, false, k -> k == 1 ? Q.HALF : Functions.BERNOULLI.q(k)).num());
  }
}
