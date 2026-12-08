package irvine.oeis.a100;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001045;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A100746 Inverse modulo 2 binomial transform of Jacobsthal numbers J(n).
 * @author Gregory Morse
 */
public class A100746 extends LambdaSequence {

  /** Construct the sequence. */
  public A100746() {
    this(new A001045());
  }

  private A100746(final A001045 model) {
    super(0, n -> BinomialTransformTerms.parity(n, Parity.INVERSE, model::a));
  }
}
