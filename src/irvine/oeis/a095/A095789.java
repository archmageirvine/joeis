package irvine.oeis.a095;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A095789 Main diagonal of table A095788 of iterated binomial transforms of A095148, which also forms the antidiagonal sums shift right.
 * antidiagonal sums shift right.
 * @author Gregory Morse
 */
public class A095789 extends LambdaSequence {

  /** Construct the sequence. */
  public A095789() {
    this(new A095148());
  }

  private A095789(final A095148 model) {
    super(0, n -> BinomialTransformTerms.weighted(n, n, model::a));
  }
}
