package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A257106 Denominators of the inverse binomial transform of the Bernoulli numbers with B(1)=2/3.
 * @author Gregory Morse
 */
public class A257106 extends LambdaSequence {

  /** Construct the sequence. */
  public A257106() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> k == 1 ? new Q(2, 3) : Functions.BERNOULLI.q(k)).den());
  }
}
