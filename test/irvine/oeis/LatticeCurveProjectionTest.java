package irvine.oeis;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;
import irvine.oeis.a275.A275103;
import irvine.oeis.a334.A334188;
import irvine.oeis.a334.A334220;
import irvine.oeis.a334.A334221;
import irvine.oeis.a334.A334222;
import irvine.oeis.a334.A334223;
import irvine.oeis.a334.A334474;
import irvine.oeis.a334.A334475;
import irvine.oeis.a334.A334476;
import irvine.oeis.a339.A339455;
import irvine.oeis.a339.A339456;
import junit.framework.TestCase;

/**
 * Tests for lattice curves and projections.
 * @author Gregory Morse
 */
public class LatticeCurveProjectionTest extends TestCase {

  public void testSignedSquareCurve() {
    final A334188 inverse = new A334188();
    final Sequence xf = new A334220();
    final Sequence yf = new A334221();
    final A334222 xb = new A334222();
    final A334223 yb = new A334223();
    for (int n = 0; n <= 2000; ++n) {
      assertEquals(Z.valueOf(n), inverse.matrixElement(yf.next().intValueExact(), xf.next().intValueExact()));
      assertEquals(Z.valueOf(-n), inverse.matrixElement(yb.next().intValueExact(), xb.next().intValueExact()));
    }
    // At n = 1 the backward point is (0,1), not (1,1).
    assertEquals(Z.NEG_ONE, inverse.matrixElement(1, 0));
    assertEquals(Z.valueOf(-6), inverse.matrixElement(1, 1));
  }

  public void testTriangularInverse() {
    final A334474 inverse = new A334474();
    final A334475 x = new A334475();
    final A334476 y = new A334476();
    for (int n = 0; n <= 8255; ++n) {
      assertEquals(Z.valueOf(n), inverse.matrixElement(y.next().intValueExact(), x.next().intValueExact()));
    }
  }

  private static void buildSteps(final List<int[]> result, final int level) {
    if (level == 0) {
      result.add(new int[] {1, 0});
      return;
    }
    final int span = 1 << (level - 1);
    for (int k = 0; k < 4; ++k) {
      buildSteps(result, level - 1);
      if (k < 3) {
        for (int p = 0; p < (k == 1 ? 2 * span : span); ++p) {
          result.add(k == 1 ? new int[] {0, -1} : new int[] {-1, 1});
        }
      }
    }
  }

  public void testHexagonalBridges() {
    final List<int[]> steps = new ArrayList<>();
    buildSteps(steps, 5);
    final A339455 x = new A339455();
    final A339456 y = new A339456();
    assertEquals(Z.ZERO, x.next());
    assertEquals(Z.ZERO, y.next());
    int u = 0;
    int v = 0;
    for (final int[] step : steps) {
      u += step[0];
      v += step[1];
      assertEquals(Z.valueOf(u), x.next());
      assertEquals(Z.valueOf(v), y.next());
    }
  }

  public void testGreedyLines() {
    final int[] x = new int[256];
    final int[] y = new int[256];
    final int[] a = new int[256];
    final Sequence xs = new A059252();
    final Sequence ys = new A059253();
    final Sequence seq = new A275103();
    for (int n = 0; n < a.length; ++n) {
      x[n] = xs.next().intValueExact();
      y[n] = ys.next().intValueExact();
      final BitSet forbidden = new BitSet();
      for (int k = 0; k < n; ++k) {
        final int dx = x[n] - x[k];
        final int dy = y[n] - y[k];
        if (dx == 0 || dy == 0 || Math.abs(dx) == Math.abs(dy)) {
          forbidden.set(a[k]);
        }
      }
      a[n] = forbidden.nextClearBit(1);
      assertEquals(Z.valueOf(a[n]), seq.next());
    }
  }
}
