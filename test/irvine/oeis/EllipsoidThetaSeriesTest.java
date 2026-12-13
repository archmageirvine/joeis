package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent integer-box counts for exact theta ellipsoids.
 * @author Gregory Morse
 */
public class EllipsoidThetaSeriesTest extends TestCase {

  public void testShear() {
    // The form (x+17y)^2+y^2 contains very short vectors outside small boxes.
    final Sequence count = new EllipsoidThetaSeries(new long[][] {{1, 17}, {17, 290}}, 1);
    final int n = 160;
    final int[] bins = new int[n + 1];
    for (int x = -n; x <= n; ++x) {
      for (int y = -n; y <= n; ++y) {
        final int norm = x * x + y * y;
        if (norm <= n) {
          ++bins[norm];
        }
      }
    }
    for (final int b : bins) {
      assertEquals(Z.valueOf(b), count.next());
    }
  }

  public void testIntegralMixedForm() {
    final long[][] gram = {{2, 1, 2}, {1, 8, -1}, {2, -1, 12}};
    final Sequence count = new EllipsoidThetaSeries(gram, 2);
    final int n = 75;
    final int[] bins = new int[n + 1];
    // Completing squares in x gives (x+y/2+z)^2+15y^2/4-2yz+5z^2.
    for (int x = -32; x <= 32; ++x) {
      for (int y = -32; y <= 32; ++y) {
        for (int z = -32; z <= 32; ++z) {
          final int norm = x * x + 4 * y * y + 6 * z * z + x * y + 2 * x * z - y * z;
          if (norm <= n) {
            ++bins[norm];
          }
        }
      }
    }
    for (final int b : bins) {
      assertEquals(Z.valueOf(b), count.next());
    }
  }
}
