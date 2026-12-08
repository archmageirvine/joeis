package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.a241.A241719;
import junit.framework.TestCase;

/**
 * Tests distinct part composition counts against direct composition enumeration.
 * @author Gregory Morse
 */
public class DistinctCompositionCountsTest extends TestCase {

  private static long literal(final int rest, final int used, final int first, final int stride, final int gap, final boolean require) {
    if (rest == 0) {
      return !require || (used & (1 << first)) != 0 ? 1 : 0;
    }
    long count = 0;
    for (int p = first; p <= rest; p += stride) {
      boolean admissible = true;
      for (int q = Math.max(1, p - stride * gap + 1); q < p + stride * gap; ++q) {
        admissible &= (used & (1 << q)) == 0;
      }
      if (admissible) {
        count += literal(rest - p, used | (1 << p), first, stride, gap, require);
      }
    }
    return count;
  }

  private static long descents(final int rest, final int used, final int previous, final int needed) {
    if (needed < 0) {
      return 0;
    }
    if (rest == 0) {
      return needed == 0 ? 1 : 0;
    }
    long count = 0;
    for (int p = 1; p <= rest; ++p) {
      if ((used & (1 << p)) == 0) {
        count += descents(rest - p, used | (1 << p), p, needed - (previous > p ? 1 : 0));
      }
    }
    return count;
  }

  public void testStaircases() {
    final DistinctCompositionCounts counts = new DistinctCompositionCounts();
    for (int first = 1; first <= 3; ++first) {
      for (int stride = 1; stride <= 3; ++stride) {
        for (int gap = 1; gap <= 2; ++gap) {
          for (int f = 0; f <= 1; ++f) {
            final boolean required = f != 0;
            final Function<Long, Z> seq = counts.arithmetic(first, stride, gap, required);
            for (int n = 0; n <= 14; ++n) {
              assertEquals(Z.valueOf(literal(n, 0, first, stride, gap, required)), seq.apply((long) n));
            }
          }
        }
      }
    }
  }

  public void testDescents() {
    final A241719 triangle = new A241719();
    for (int n = 0; n <= 12; ++n) {
      for (int k = 0; k <= 3; ++k) {
        assertEquals(Z.valueOf(descents(n, 0, 0, k)), triangle.triangleElement(n, k));
      }
    }
  }
}
