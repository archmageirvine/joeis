package irvine.oeis.a358;

import irvine.oeis.PrimeIndexRows;

/**
 * A358136 Irregular triangle read by rows whose n-th row lists the partial sums of the prime indices of n (row n of A112798).
 * @author Gregory Morse
 */
public class A358136 extends PrimeIndexRows {

  static int[] partialSums(final int[] p) {
    final int[] r = reverse(p);
    for (int i = 1; i < r.length; ++i) {
      r[i] = Math.addExact(r[i], r[i - 1]);
    }
    return r;
  }

  /** Construct the sequence. */
  public A358136() {
    super(2, A358136::partialSums);
  }
}
