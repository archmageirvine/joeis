package irvine.oeis.a385;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A385123 Triangle Read by rows: T(n,k) is the number of rooted ordered trees with n non-root nodes with non-root node labels in {1,..,k} such that all labels appear at least once in all groups of sibling nodes.
 * @author Gregory Morse
 */
public class A385123 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // A vertex of positive degree d admits k! S(d,k) surjective labellings.
    final Z[] choices = new Z[n + 1];
    final Z f = Functions.FACTORIAL.z(k);
    for (int d = k; d <= n; ++d) {
      choices[d] = f.multiply(Functions.STIRLING2.z(d, k));
    }
    final Z[] c = new Z[n + 1];
    Arrays.fill(c, Z.ZERO);
    c[0] = Z.ONE;
    for (int i = 0; i <= n; ++i) {
      for (int j = n; j >= k; --j) {
        for (int d = k; d <= j; ++d) {
          c[j] = c[j].add(c[j - d].multiply(choices[d]));
        }
      }
    }
    return c[n].divide(n + 1);
  }
}
