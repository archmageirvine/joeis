package irvine.oeis.a099;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A099899 Multiplies by 4 and shifts right under the XOR BINOMIAL transform (A099898).
 * @author Gregory Morse
 */
public class A099899 extends LambdaSequence {

  /** Construct the sequence. */
  public A099899() {
    this(new A099898());
  }

  private A099899(final A099898 model) {
    super(0, n -> BinomialTransformTerms.parity(n, Parity.XOR, model::a));
  }
}
