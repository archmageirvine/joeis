package irvine.oeis.a116;

import irvine.oeis.a289.A289656;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A116672 Triangle read by rows in which the binomial transform of the n-th row gives the Euler transform of the n-th diagonal of Pascal's triangle (A007318).
 * n-th diagonal of Pascal's triangle (A007318).
 * @author Gregory Morse
 */
public class A116672 extends LambdaTriangle {

  /** Construct the sequence. */
  public A116672() {
    this(new A289656());
  }

  private A116672(final A289656 model) {
    super(1, 1, 0, (n, k) -> BinomialTransformTerms.weighted(k, -1, j -> model.a(n, j)));
  }
}
