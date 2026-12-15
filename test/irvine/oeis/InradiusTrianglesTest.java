package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class InradiusTrianglesTest extends TestCase {

  public void testSmallPerimeters() {
    for (int n = 1; n <= 6; ++n) {
      final List<Z> expected = new ArrayList<>();
      for (int p = 3; p <= 200; ++p) {
        for (int a = 1; 3 * a <= p; ++a) {
          for (int b = a; 2 * b <= p - a; ++b) {
            final int c = p - a - b;
            if ((p - 2 * a) * (p - 2 * b) * (p - 2 * c) == 16 * n * n * p) {
              expected.add(Z.valueOf(p));
            }
          }
        }
      }
      final List<Z> actual = InradiusTriangles.perimeters(n, 1);
      actual.removeIf(x -> x.intValueExact() > 200);
      assertEquals(expected, actual);
    }
  }
}
