package irvine.oeis.a095;

import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaArray;

/**
 * A095788 Table, read by antidiagonals, of iterated binomial transforms of A095148, which also forms the antidiagonal sums shift right.
 * antidiagonal sums shift right.
 * @author Gregory Morse
 */
public class A095788 extends LambdaArray {

  /** Construct the sequence. */
  public A095788() {
    this(new A095148());
  }

  private A095788(final A095148 model) {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, k, model::a));
  }
}
