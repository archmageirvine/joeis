package irvine.oeis.a356;

import java.util.Arrays;

import irvine.oeis.PrimeIndexRows;

/**
 * A356226 Irregular triangle giving the lengths of maximal gapless submultisets of the prime indices of n.
 * @author Gregory Morse
 */
public class A356226 extends PrimeIndexRows {

  static int[] lengths(final int[] p) {
    final int[] r = new int[p.length];
    int k = 0;
    for (int i = p.length - 1; i >= 0; --i) {
      if (i == p.length - 1 || p[i] - p[i + 1] > 1) {
        ++k;
      }
      ++r[k - 1];
    }
    return Arrays.copyOf(r, k);
  }

  /** Construct the sequence. */
  public A356226() {
    super(1, A356226::lengths);
  }
}
