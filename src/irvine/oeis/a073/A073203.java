package irvine.oeis.a073;

import irvine.math.z.Z;

/**
 * A073203 Array of maximum cycle length sequences for the table A073200.
 * @author Gregory Morse
 */
public class A073203 extends A073201 {

  @Override
  protected Z statistic(final int[] p) {
    final boolean[] seen = new boolean[p.length];
    int max = 0;
    for (int k = 0; k < p.length; ++k) {
      int length = 0;
      for (int j = k; !seen[j]; j = p[j]) {
        seen[j] = true;
        ++length;
      }
      max = Math.max(max, length);
    }
    return Z.valueOf(max);
  }
}
