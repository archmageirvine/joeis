package irvine.oeis.a101;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a100.A100735;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A101554 Second inverse mod 2 binomial transform of 2^n.
 * @author Gregory Morse
 */
public class A101554 extends LambdaSequence {

  /** Construct the sequence. */
  public A101554() {
    this(new A100735());
  }

  private A101554(final A100735 model) {
    super(0, n -> BinomialTransformTerms.parity(2 * n, Parity.INVERSE, model::a));
  }
}
