package irvine.oeis.a173;

import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A173296 Numerators of the inverse binomial transform of the Leibniz series for Pi/4.
 * @author Gregory Morse
 */
public class A173296 extends LambdaSequence {

  /** Construct the sequence. */
  public A173296() {
    super(0, n -> BinomialTransformTerms.rational(n, true, k -> new Q((k & 1) == 0 ? 1 : -1, 2 * k + 1)).num());
  }
}
