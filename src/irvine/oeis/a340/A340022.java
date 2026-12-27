package irvine.oeis.a340;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A340022 Number of graphs with vertices labeled with positive integers summing to n.
 * @author Gregory Morse
 */
public class A340022 extends Sequence0 {

  private int mN = -1;

  // Burnside sum over vertex cycle types. Weight each term by n! so that
  // the reciprocal centralizer orders are exact divisions at every step.
  private Z count(final int[] parts, final int k, final int mult, final int degree, final int orbits, final Z weight, final Z[] labels) {
    final int last = k == 0 ? 1 : parts[k - 1];
    Z sum = Z.ZERO;
    for (int d = last; d <= degree; ++d) {
      final int copies = d == last ? mult + 1 : 1;
      final Z w = weight.divide((long) d * copies);
      // A new d-cycle adds floor(d/2) internal edge orbits.
      int e = orbits + d / 2;
      for (int j = 0; j < k; ++j) {
        e += Functions.GCD.i(d, parts[j]);
      }
      parts[k] = d;
      // The label of this cycle contributes a positive multiple of d.
      final int rem = degree - d;
      final Z[] next = Arrays.copyOf(labels, rem + 1);
      for (int j = d; j <= rem; ++j) {
        next[j] = next[j].add(next[j - d]);
      }
      if (!next[rem].isZero()) {
        sum = sum.add(w.multiply(next[rem]).shiftLeft(e));
      }
      if (rem >= d) {
        sum = sum.add(count(parts, k + 1, copies, rem, e, w, next));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[] labels = new Z[mN + 1];
    Arrays.fill(labels, Z.ZERO);
    labels[0] = Z.ONE;
    final Z f = Functions.FACTORIAL.z(mN);
    return count(new int[mN], 0, 0, mN, 0, f, labels).divide(f);
  }
}
