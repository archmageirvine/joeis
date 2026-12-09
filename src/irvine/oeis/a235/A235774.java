package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A235774 Let b(k) = A164555(k)/A027642(k), the sequence of "original" Bernoulli numbers with -1 instead of A164555(0)=1; then a(n) = numerator of the n-th term of the binomial transform of the b(k) sequence.
 * A164555(0)=1; then a(n) = numerator of the n-th term of the binomial transform of the b(k) sequence.
 * @author Gregory Morse
 */
public class A235774 extends LambdaSequence {

  /** Construct the sequence. */
  public A235774() {
    super(0, n -> BinomialTransformTerms.rational(n, false, k -> k == 0 ? Q.NEG_ONE : (k == 1 ? Q.HALF : Functions.BERNOULLI.q(k))).num());
  }
}
