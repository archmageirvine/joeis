package irvine.oeis.a007;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a002.A002854;

/**
 * A007127 Definition (1): Number of unlabeled strength-2 Eulerian graphs with n nodes.
 * @author Gregory Morse
 */
public class A007127 extends A002854 {

  // Burnside on signed graphs. Split the cycles of each length according
  // to the product of the vertex signs around the cycle. An edge orbit
  // has three choices if its sign returns unchanged, otherwise only absence.
  private Z fixed(final int[] j, final int[] neg, final int k, final int orbits) {
    if (k == j.length) {
      return Z.THREE.pow(orbits);
    }
    if (j[k] == 0) {
      return fixed(j, neg, k + 1, orbits);
    }
    Z sum = Z.ZERO;
    for (int h = 0; h <= j[k]; ++h) {
      neg[k] = h;
      final int pos = j[k] - h;
      int e = orbits + pos * (k / 2) + h * ((k - 1) / 2);
      e += k * (pos * (pos - 1) + h * (h - 1)) / 2;
      for (int r = 1; r < k; ++r) {
        if (j[r] != 0) {
          final int g = Functions.GCD.i(k, r);
          final int a = ((k / g) & 1) == 0 ? 0 : neg[r];
          final int b = ((r / g) & 1) == 0 ? 0 : h;
          e += g * ((j[r] - a) * (j[k] - b) + a * b);
        }
      }
      sum = sum.add(fixed(j, neg, k + 1, e).multiply(Binomial.binomial(j[k], h)));
    }
    return sum;
  }

  @Override
  protected Q m(final int[] j) {
    int cycles = 0;
    for (final int count : j) {
      cycles += count;
    }
    return new Q(fixed(j, new int[j.length], 1, 0), Z.ONE.shiftLeft(cycles));
  }
}
