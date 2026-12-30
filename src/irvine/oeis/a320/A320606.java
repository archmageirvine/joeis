package irvine.oeis.a320;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A320606 Regular triangle read by rows where T(n,k) is the number of k-uniform hypergraphs spanning n labeled vertices where every two vertices appear together in some edge, n &gt;= 0, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A320606 extends BaseTriangle {

  /** Construct the sequence. */
  public A320606() {
    super(1, 0, 0);
  }

  // Inclusion-exclusion over the pairs not covered by any hyperedge.
  private Z count(final Z[] pairs, final int i, final Z allowed) {
    if (i == pairs.length) {
      return Z.ONE.shiftLeft(allowed.bitCount());
    }
    final Z reduced = allowed.andNot(pairs[i]);
    return reduced.equals(allowed) ? Z.ZERO : count(pairs, i + 1, allowed).subtract(count(pairs, i + 1, reduced));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n < 2 || k < 2) {
      return n == k ? Z.ONE : Z.ZERO;
    }
    if (n >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException();
    }
    final Z[] pairs = new Z[n * (n - 1) / 2];
    Arrays.fill(pairs, Z.ZERO);
    int edges = 0;
    for (int s = 1; s < 1 << n; ++s) {
      if (Integer.bitCount(s) == k) {
        int p = 0;
        for (int i = 0; i < n; ++i) {
          for (int j = 0; j < i; ++j) {
            if ((s & (1 << i)) != 0 && (s & (1 << j)) != 0) {
              pairs[p] = pairs[p].setBit(edges);
            }
            ++p;
          }
        }
        ++edges;
      }
    }
    return count(pairs, 0, Z.ONE.shiftLeft(edges).subtract(1));
  }
}
