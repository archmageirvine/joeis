package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A399342 Array read by ascending antidiagonals: A(n, k) = (1/k) * Sum_{j=0..n} A(n-j, k-1) * A(j, 1) * binomial(n+k, j+1) * binomial(n, j) for k &gt;= 2, A(0, k) = 1, A(n, 0) = 0^n, and A(n, 1) = Sum_{j=1..n} j! * A(n-j, j).
 * @author Gregory Morse
 */
public class A399342 extends BoundedLambdaArray {

  private A399342(final A399444 t) {
    super(0, 0, 0, 1, (n, k) -> t.a(n, k).divide(Functions.FACTORIAL.z(k)));
  }

  /** Construct the sequence. */
  public A399342() {
    this(new A399444());
  }
}
