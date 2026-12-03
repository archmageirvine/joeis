package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests matching inclusion-exclusion against literal allowed-edge matching.
 * @author Gregory Morse
 */
public class ShortChordExclusionTest extends TestCase {

  private static long literal(final int vertices, final int remaining, final int minimum, final boolean circular) {
    if (remaining == 0) {
      return 1;
    }
    final int i = Integer.numberOfTrailingZeros(remaining);
    final int others = remaining & (remaining - 1);
    long total = 0;
    for (int j = i + 1; j < vertices; ++j) {
      final int distance = circular ? Math.min(j - i, vertices - j + i) : j - i;
      if (distance >= minimum && (others & 1 << j) != 0) {
        total += literal(vertices, others ^ (1 << j), minimum, circular);
      }
    }
    return total;
  }

  public void testColumns() {
    for (int minimum = 1; minimum <= 5; ++minimum) {
      for (final boolean circular : new boolean[] {false, true}) {
        final Sequence seq = new ShortChordExclusionSequence(0, minimum, circular);
        for (int n = 0; n <= 6; ++n) {
          final int vertices = 2 * n;
          assertEquals(Z.valueOf(literal(vertices, (1 << vertices) - 1, minimum, circular)), seq.next());
        }
      }
    }
  }

  public void testLinearTriangle() {
    final Sequence seq = new ShortChordExclusionSequence(1, 0, false);
    for (int n = 1; n <= 5; ++n) {
      for (int k = 1; k <= n; ++k) {
        assertEquals(Z.valueOf(literal(2 * n, (1 << (2 * n)) - 1, k, false)), seq.next());
      }
    }
  }

  public void testCircularWide() {
    final Sequence seq = new ShortChordExclusionSequence(0, 11, true);
    for (int n = 0; n < 12; ++n) {
      assertEquals(n == 0 || n == 11 ? Z.ONE : Z.ZERO, seq.next());
    }
    assertEquals(Z.valueOf(literal(24, (1 << 24) - 1, 11, true)), seq.next());
  }

  public void testExactTriangle() {
    final Sequence seq = new ShortChordExclusionSequence(0, 0, true, true);
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n <= 5; ++n) {
      assertEquals(Z.ZERO, seq.next());
      final int mask = (1 << (2 * n)) - 1;
      for (int k = 1; k <= n; ++k) {
        assertEquals(Z.valueOf(literal(2 * n, mask, k, true) - literal(2 * n, mask, k + 1, true)), seq.next());
      }
    }
  }

  public void testLongLinearChord() {
    final Sequence seq = new ShortChordExclusionSequence(31, 30, false);
    final long seed = literal(6, (1 << 6) - 1, 2, false);
    assertEquals(Z.valueOf(seed).shiftLeft(28), seq.next());
  }
}
