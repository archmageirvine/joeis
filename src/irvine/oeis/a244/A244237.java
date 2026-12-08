package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A244237 Numerators of the inverse binomial transform of (-1 followed by A164555(n+1)/A027642(n+1)).
 * @author Gregory Morse
 */
public class A244237 extends LambdaSequence {

  /** Construct the sequence. */
  public A244237() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> k == 0 ? Q.NEG_ONE : (k == 1 ? Q.HALF : Functions.BERNOULLI.q(k))).num());
  }
}
