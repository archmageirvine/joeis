package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A174290 Numerators of the inverse binomial transform of the sequence of nonzero Bernoulli numbers.
 * @author Gregory Morse
 */
public class A174290 extends LambdaSequence {

  /** Construct the sequence. */
  public A174290() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> k == 1 ? Q.HALF.negate() : Functions.BERNOULLI.q(2 * Math.max(0, k - 1))).num());
  }
}
