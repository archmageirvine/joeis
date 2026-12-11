package irvine.oeis.base;

import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the row conventions and exact factorization statistics on small records.
 * @author Gregory Morse
 */
public class HighlyCompositeFactorizationArrayTest extends TestCase {

  public void testInitialRows() {
    for (final HighlyCompositeFactorizationArray.Mode mode : HighlyCompositeFactorizationArray.Mode.values()) {
      final Z expected = mode == HighlyCompositeFactorizationArray.Mode.RADICAL_QUOTIENTS ? Z.ONE : Z.ZERO;
      assertEquals(expected, new HighlyCompositeFactorizationArray(mode).next());
    }
  }

  public void testThreeDistinctPrimes() {
    final Z n = Z.valueOf(120);
    assertEquals(List.of(Z.THREE, Z.ONE, Z.ONE),
      HighlyCompositeFactorizationArray.row(n, HighlyCompositeFactorizationArray.Mode.EXPONENTS));
    assertEquals(List.of(Z.THREE),
      HighlyCompositeFactorizationArray.row(n, HighlyCompositeFactorizationArray.Mode.REPEATED_EXPONENTS));
    assertEquals(List.of(Z.TWO, Z.THREE, Z.FIVE),
      HighlyCompositeFactorizationArray.row(n, HighlyCompositeFactorizationArray.Mode.PRIMES));
    assertEquals(List.of(Z.ONE, Z.ONE, Z.THREE),
      HighlyCompositeFactorizationArray.row(n, HighlyCompositeFactorizationArray.Mode.PRIMORIALS));
    assertEquals(List.of(n, Z.FOUR, Z.TWO, Z.ONE),
      HighlyCompositeFactorizationArray.row(n, HighlyCompositeFactorizationArray.Mode.RADICAL_QUOTIENTS));
  }
}
