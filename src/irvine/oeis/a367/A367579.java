package irvine.oeis.a367;

import java.util.Arrays;

import irvine.oeis.PrimeIndexRows;

/**
 * A367579 Irregular triangle read by rows where row n is the multiset multiplicity kernel (MMK) of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A367579 extends PrimeIndexRows {

  static int[] kernel(final int[] p, final boolean largest) {
    // All parts with the same multiplicity use the same representative.
    final int[] rep = new int[p.length + 1];
    final int[] counts = new int[p.length];
    int k = 0;
    for (int i = 0; i < p.length; ) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      final int m = i - start;
      if (rep[m] == 0 || (largest ? p[start] > rep[m] : p[start] < rep[m])) {
        rep[m] = p[start];
      }
      counts[k++] = m;
    }
    final int[] r = new int[k];
    for (int i = 0; i < k; ++i) {
      r[i] = rep[counts[i]];
    }
    Arrays.sort(r);
    return r;
  }

  /** Construct the sequence. */
  public A367579() {
    super(1, p -> kernel(p, false));
  }
}
