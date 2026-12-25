package irvine.oeis.a128;

import irvine.oeis.QFactorialPolynomials;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A128564 Triangle, read by rows, where T(n,k) equals the number of permutations of {1..n+1} with [(nk+k)/2] inversions for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A128564 extends BoundedLambdaTable {

  private A128564(final QFactorialPolynomials polynomial) {
    super(0, 0, 1, 0, n -> n,
      (n, k) -> polynomial.coefficient(n + 1, Math.toIntExact((n + 1L) * k / 2)));
  }

  /** Construct the sequence. */
  public A128564() {
    this(new QFactorialPolynomials(1));
  }
}
