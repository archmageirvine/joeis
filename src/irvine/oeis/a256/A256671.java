package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A256671 Numerators of the inverse binomial transform of Bernoulli(n+2).
 * @author Gregory Morse
 */
public class A256671 extends LambdaSequence {

  /** Construct the sequence. */
  public A256671() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> Functions.BERNOULLI.q(k + 2)).num());
  }
}
