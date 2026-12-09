package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A307974 Inverse binomial transform of the "original" Bernoulli numbers [A164555(n)/A027642(n)] with 1 and 1/2 swapped. Numerators.
 * swapped. Numerators.
 * @author Gregory Morse
 */
public class A307974 extends LambdaSequence {

  /** Construct the sequence. */
  public A307974() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> k == 0 ? Q.HALF : k == 1 ? Q.ONE : Functions.BERNOULLI.q(k)).num());
  }
}
