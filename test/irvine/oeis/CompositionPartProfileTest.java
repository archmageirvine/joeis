package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests packed part profiles against literal compositions.
 * @author Gregory Morse
 */
public class CompositionPartProfileTest extends TestCase {

  private static void histogram(final int rest, final int used, final long[] counts, final long[] signed) {
    if (rest == 0) {
      ++counts[Integer.bitCount(used)];
      ++signed[15 + Integer.bitCount(used & 0xaaaaaaaa) - Integer.bitCount(used & 0x55555555)];
      return;
    }
    for (int p = 1; p <= rest; ++p) {
      histogram(rest - p, used | (1 << p), counts, signed);
    }
  }

  public void testProfiles() {
    final CompositionPartProfile sizes = new CompositionPartProfile(false);
    final CompositionPartProfile parity = new CompositionPartProfile(true);
    for (int n = 0; n <= 15; ++n) {
      final long[] counts = new long[16];
      final long[] signed = new long[31];
      histogram(n, 0, counts, signed);
      for (int k = 0; k < counts.length; ++k) {
        assertEquals(Z.valueOf(counts[k]), sizes.count(n, k));
      }
      for (int k = 0; k < signed.length; ++k) {
        assertEquals(Z.valueOf(signed[k]), parity.count(n, k - 15));
      }
    }
  }

  public void testRebuild() {
    final CompositionPartProfile sizes = new CompositionPartProfile(false);
    final CompositionPartProfile parity = new CompositionPartProfile(true);
    final Z single = parity.count(16, 1);
    for (int n : new int[] {17, 33, 65}) {
      Z unsigned = Z.ZERO;
      Z signed = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        unsigned = unsigned.add(sizes.count(n, k));
      }
      for (int k = -n; k <= n; ++k) {
        signed = signed.add(parity.count(n, k));
      }
      assertEquals(Z.ONE.shiftLeft(n - 1), unsigned);
      assertEquals(unsigned, signed);
      assertEquals(single, parity.count(16, 1));
    }
  }

  private static void overline(final int rest, final int used, final int len, final long[] totals) {
    if (rest == 0) {
      final long choices = 1L << Integer.bitCount(used);
      totals[0] += choices;
      totals[1] += len * choices;
      return;
    }
    for (int p = 1; p <= rest; ++p) {
      overline(rest - p, used | (1 << p), len + 1, totals);
    }
  }

  public void testOvercompositions() {
    final Function<Long, Z> counts = CompositionPartProfile.overcompositions(false);
    final Function<Long, Z> lengths = CompositionPartProfile.overcompositions(true);
    for (long n = 0; n <= 17; ++n) {
      final long[] totals = new long[2];
      overline((int) n, 0, 0, totals);
      assertEquals(Z.valueOf(totals[0]), counts.apply(n));
      assertEquals(Z.valueOf(totals[1]), lengths.apply(n));
    }
  }
}
