package irvine.oeis.a371;

/**
 * A371248 Square array A(n, k), n, k &gt; 0, read and filled in the greedy way by upward antidiagonals with distinct positive integers such that for any k &gt; 0, the terms in the k-th column are congruent modulo k.
 * @author Gregory Morse
 */
public class A371248 extends A371246 {

  @Override
  protected int choose(final int n, final int k) {
    return super.choose(k, n);
  }
}
