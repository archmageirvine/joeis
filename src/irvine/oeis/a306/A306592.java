package irvine.oeis.a306;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A306592 Number of ways to write n as u^2 + 2*v^2 + 3*x^2 + 4*y^2 + 5*z^2, where u,v,x,y,z are generalized pentagonal numbers (A001318).
 * @author Gregory Morse
 */
public class A306592 extends SparseAdditiveCounts {

  private static long pentagonal(final int k) {
    final long m = (k + 1L) / 2;
    return m * (3 * m + ((k & 1) == 0 ? 1 : -1)) / 2;
  }

  private static long squaredPentagonal(final int k) {
    final long p = pentagonal(k);
    return p * p;
  }

  /** Construct the sequence. */
  public A306592() {
    super(0, false, A306592::squaredPentagonal, k -> 2 * squaredPentagonal(k), k -> 3 * squaredPentagonal(k), k -> 4 * squaredPentagonal(k), k -> 5 * squaredPentagonal(k));
  }
}
