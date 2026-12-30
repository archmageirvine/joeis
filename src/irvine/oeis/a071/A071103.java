package irvine.oeis.a071;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A071103 Number of perfect matchings in variant of n X n+2 Aztec rectangle graph.
 * @author Gregory Morse
 */
public class A071103 extends Sequence1 {

  private int mN = 0;

  // In diagonal coordinates the graph is a rectangular grid with white
  // vertices at cell centers (including the two side half-cells). Orient
  // grid edges right and up, with white-to-corner signs +,+,+,- in
  // reading order. Each white vertex must match a grid vertex, leaving
  // exactly two grid vertices to match one another.
  //
  // The white rows of the Pfaffian matrix impose (1-x)R[i+1]=(1+x)R[i]
  // on consecutive row polynomials. Thus a strip of m rows has kernel
  // R[i]=(1+x)^i (1-x)^(m-1-i) f. Each step removing a factor (1-x)
  // contributes the resultant with (1+x)^i, namely 2^i, to the minors.
  protected static void strip(final Z[][] rows, final int start, final int m, final Z[] f) {
    final Z[] r = Arrays.copyOf(f, f.length + m - 1);
    Arrays.fill(r, f.length, r.length, Z.ZERO);
    for (int i = 1; i < m; ++i) {
      for (int j = f.length + i - 1; j > 0; --j) {
        r[j] = r[j].subtract(r[j - 1]);
      }
    }
    rows[start] = r;
    for (int i = 1; i < m; ++i) {
      final Z[] prev = rows[start + i - 1];
      final Z[] next = new Z[r.length];
      next[0] = prev[0];
      for (int j = 1; j < r.length; ++j) {
        next[j] = next[j - 1].add(prev[j]).add(prev[j - 1]);
      }
      rows[start + i] = next;
    }
  }

  // Expand along the one remaining grid edge. With a central hole,
  // reverse the vertical signs along a cut from the hole to the right.
  protected static Z pairing(final Z[][] a, final Z[][] b, final int cut) {
    Z sum = Z.ZERO;
    for (int i = 0; i < a.length; ++i) {
      for (int j = 0; j < a[i].length; ++j) {
        if (j > 0) {
          sum = sum.add(a[i][j - 1].multiply(b[i][j])).subtract(b[i][j - 1].multiply(a[i][j]));
        }
        if (i > 0) {
          final Z v = a[i - 1][j].multiply(b[i][j]).subtract(b[i - 1][j].multiply(a[i][j]));
          sum = sum.signedAdd(i == cut && j >= cut, v);
        }
      }
    }
    return sum.abs();
  }

  @Override
  public Z next() {
    final int m = ++mN + 1;
    final Z[][] a = new Z[m][];
    final Z[][] b = new Z[m][];
    strip(a, 0, m, new Z[] {Z.ONE, Z.ZERO});
    strip(b, 0, m, new Z[] {Z.ZERO, Z.ONE});
    return pairing(a, b, 0).shiftLeft((long) m * (m - 1) / 2);
  }
}
