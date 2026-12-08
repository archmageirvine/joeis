package irvine.oeis.a101;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A101122 XOR BINOMIAL transform of A101119.
 * @author Gregory Morse
 */
public class A101122 extends LambdaSequence {

  /** Construct the sequence. */
  public A101122() {
    this(new A101119());
  }

  private A101122(final A101119 model) {
    super(1, n -> BinomialTransformTerms.parity(n - 1, Parity.XOR, k -> model.a(k + 1)));
  }
}
