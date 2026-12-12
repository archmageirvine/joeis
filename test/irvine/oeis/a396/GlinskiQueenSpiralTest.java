package irvine.oeis.a396;

import irvine.math.HexSpiral;
import irvine.math.lattice.EisensteinSpiral;
import irvine.math.lattice.EisensteinSpiral.Point;
import irvine.math.lattice.EisensteinSpiralGeometry;
import irvine.math.z.Z;
import irvine.oeis.a094.A094926;
import irvine.oeis.a363.A363765;
import junit.framework.TestCase;

/**
 * Tests hexagonal spiral coordinates and related sequences.
 * @author Gregory Morse
 */
public class GlinskiQueenSpiralTest extends TestCase {

  public void testCoordinates() {
    final HexSpiral spiral = new HexSpiral();
    for (long n = 0; n < 20000; ++n) {
      final long packed = spiral.next();
      final Point p = EisensteinSpiral.point(n);
      assertEquals(HexSpiral.q(packed) + HexSpiral.r(packed), p.x());
      assertEquals(HexSpiral.r(packed), p.y());
      assertEquals(n, EisensteinSpiralGeometry.index(p.x(), p.y()));
      for (final long k : EisensteinSpiralGeometry.neighbors(n)) {
        final Point q = EisensteinSpiral.point(k);
        final long dx = p.x() - q.x();
        final long dy = p.y() - q.y();
        assertEquals(1, dx * dx - dx * dy + dy * dy);
      }
    }
  }

  public void testQueens() {
    final A396294 black = new A396294();
    final A396295 red = new A396295();
    for (final long n : new long[] {0, 3, 5, 13, 14, 40}) {
      assertEquals(Z.valueOf(n), black.next());
    }
    for (final long n : new long[] {19, 23, 47, 57, 61, 62}) {
      assertEquals(Z.valueOf(n), red.next());
    }
  }

  public void testFibonacci() {
    final A094926 seq = new A094926();
    for (final long n : new long[] {0, 1, 1, 2, 3, 5, 8, 14, 23}) {
      assertEquals(Z.valueOf(n), seq.next());
    }
  }

  public void testDisjointDigits() {
    final A363765 seq = new A363765();
    for (int k = 0; k < 672; ++k) {
      assertNotNull(seq.next());
    }
    assertNull(seq.next());
  }
}
