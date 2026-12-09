package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A228827 Numerators of the first bisection of the inverse binomial transform of the rational sequence with e.g.f. (x/2)*(exp(-x)+1)/(exp(x)-1).
 * (x/2)*(exp(-x)+1)/(exp(x)-1).
 * @author Gregory Morse
 */
public class A228827 extends LambdaSequence {

  /** Construct the sequence. */
  public A228827() {
    super(0, n -> BinomialTransformTerms.rational(2 * n, true, k -> Functions.BERNOULLI.q(k).add(new Q((k & 1) == 0 ? k : -k, 2))).num());
  }
}
