package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import irvine.factor.util.ArithmeticDerivativePreimage;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check completeness of bounded derivative preimages with direct differentiation.
 * @author Gregory Morse
 */
public class ArithmeticDerivativePreimagesTest extends TestCase {

  public void testBoundedSearch() {
    final List<TreeSet<Z>> direct = new ArrayList<>();
    for (int k = 0; k <= 220; ++k) {
      direct.add(new TreeSet<>());
    }
    for (long n = 75; n <= 1200; ++n) {
      final Z d = Functions.ARD.z(n);
      if (d.compareTo(Z.valueOf(220)) <= 0) {
        direct.get(d.intValueExact()).add(Z.valueOf(n));
      }
    }
    for (int k = 2; k <= 220; ++k) {
      final TreeSet<Z> found = new TreeSet<>();
      ArithmeticDerivativePreimage.search(Z.valueOf(k), Z.valueOf(74), Z.valueOf(1200), n -> assertTrue(found.add(n)));
      assertEquals(direct.get(k), found);
    }
  }

  public void testBigIntegerBoundary() {
    final Z n = Z.ONE.shiftLeft(60);
    final List<Z> found = new ArrayList<>();
    ArithmeticDerivativePreimage.search(Functions.ARD.z(n), n.subtract(1), n, found::add);
    assertEquals(List.of(n), found);
  }
}
