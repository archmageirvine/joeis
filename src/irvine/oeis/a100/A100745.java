package irvine.oeis.a100;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001045;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A100745 Modulo 2 binomial transform of the Jacobsthal numbers J(n).
 * @author Gregory Morse
 */
public class A100745 extends LambdaSequence {

  /** Construct the sequence. */
  public A100745() {
    this(new A001045());
  }

  private A100745(final A001045 model) {
    super(0, n -> BinomialTransformTerms.parity(n, Parity.SUM, model::a));
  }
}
