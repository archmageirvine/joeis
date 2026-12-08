package irvine.oeis.a099;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000069;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A099895 XOR BINOMIAL transform of A000069 (Odious numbers).
 * @author Gregory Morse
 */
public class A099895 extends LambdaSequence {

  /** Construct the sequence. */
  public A099895() {
    this(new A000069());
  }

  private A099895(final A000069 model) {
    super(0, n -> BinomialTransformTerms.parity(n, Parity.XOR, k -> model.a(k + 1)));
  }
}
