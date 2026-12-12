package irvine.oeis.a287;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransformUtils;
import junit.framework.TestCase;

/**
 * Tests for the incremental rooted and free four-cactus counts.
 * @author Gregory Morse
 */
public class FourCactusTest extends TestCase {

  public void testOriginalRootedProduct() {
    final PolynomialRingField<Z> ring = new PolynomialRingField<>(IntegerField.SINGLETON);
    final Polynomial<Z> series = ring.empty();
    final A287891 rooted = new A287891();
    series.add(rooted.next());
    assertEquals(Z.ONE, series.coeff(0));
    for (int n = 1; n < 32; ++n) {
      final Polynomial<Z> block = ring.divide(ring.multiply(series,
        ring.add(ring.pow(series, 2, n), series.substitutePower(2, n)), n), Z.TWO);
      final Z expected = EulerTransformUtils.eulerTransform(block, n);
      assertEquals(expected, rooted.next());
      series.add(expected);
    }
  }

  public void testFree() {
    final A287892 free = new A287892();
    for (final int value : new int[] {1, 1, 1, 3, 7, 25}) {
      assertEquals(Z.valueOf(value), free.next());
    }
  }
}
