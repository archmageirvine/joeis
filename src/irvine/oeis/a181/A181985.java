package irvine.oeis.a181;

import irvine.math.z.Z;

/**
 * A181985 Generalized Euler numbers. Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals. A(n,k) = n-alternating permutations of length n*k.
 * @author Gregory Morse
 */
public class A181985 extends A181937 {

  /** Construct the sequence. */
  public A181985() {
    super(1);
  }

  @Override
  protected Z entry(final int n, final int k) {
    final int m = n - k + 1;
    return get(m, m * k);
  }
}
