package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403389 Number of multiplier classes of undirected circulant graphs on 2*n vertices with an odd number of perfect matchings.
 * @author Sean A. Irvine
 */
public class A403389 extends Sequence1 {

  // After Ganesh Jasawat

  private int mN = 0;

  /**
   * Return the units modulo d.
   * @param d modulus
   * @return list of units
   */
  private List<Integer> units(final int d) {
    final List<Integer> res = new ArrayList<>();
    for (int u = 1; u < d; ++u) {
      if (Functions.GCD.i(u, d) == 1) {
        res.add(u);
      }
    }
    return res;
  }

  /**
   * Compute the fixed factor for d and u.
   * @param d modulus
   * @param u multiplier
   * @return fixed factor
   */
  private Z fixedFactor(final int d, final int u) {
    // H consists of the powers of u and their negatives modulo d.
    final boolean[] h = new boolean[d];
    int hSize = 0;
    int v = 1;
    while (!h[v]) {
      h[v] = true;
      ++hSize;
      final int neg = (d - v) % d;
      if (!h[neg]) {
        h[neg] = true;
        ++hSize;
      }
      v = (int) ((long) v * u % d);
    }
    final int c = units(d).size() / hSize;
    if (d % 2 == 0) {
      return Z.ONE.shiftLeft(c);
    }

    // For odd d, determine the cycle length of multiplication by 2.
    int r = 1;
    int w = 2;
    while (!h[w]) {
      w = (int) (2L * w % d);
      ++r;
    }
    return Z.ONE.shiftLeft(r).subtract(Z.ONE).pow(c / r);
  }

  @Override
  public Z next() {
    ++mN;
    final int m = 2 * mN;

    // Divisors of m greater than or equal to 3.
    final List<Integer> divisors = new ArrayList<>();
    for (int d = 3; d <= m; ++d) {
      if (m % d == 0) {
        divisors.add(d);
      }
    }

    final List<Integer> unitsN = units(m);
    // Burnside's lemma.
    Z total = Z.ZERO;
    for (final int u : unitsN) {
      Z product = Z.ONE;
      for (final int d : divisors) {
        product = product.multiply(fixedFactor(d, u % d));
      }
      total = total.add(product);
    }
    return total.divide(unitsN.size());
  }
}
