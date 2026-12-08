package irvine.oeis;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for root lifting in prime and composite radices.
 * @author Gregory Morse
 */
public class HenselRootTest extends TestCase {

  public void testBranchedSquareRoot() {
    final HenselRoot a = HenselRoot.power(2, 2, Z.ONE, 2, Z.valueOf(17), Z.ONE);
    final HenselRoot b = HenselRoot.power(2, 2, Z.THREE, 2, Z.valueOf(17), Z.ONE);
    for (int n = 2; n < 128; ++n) {
      final Z x = a.approximation(n);
      final Z y = b.approximation(n);
      final Z mod = Z.ONE.shiftLeft(n);
      assertEquals(1L, x.mod(4));
      assertEquals(Z.ZERO, x.add(y).mod(mod));
      assertEquals(Z.ZERO, x.square().subtract(17).mod(Z.ONE.shiftLeft(n + 1)));
    }
  }

  public void testCompositeRadix() {
    final HenselRoot root = HenselRoot.polynomial(10, 3, Z.valueOf(807), 0, -1, 0, 0, 0, 1);
    final Z r = root.approximation(120);
    final Z mod = Z.TEN.pow(120);
    assertEquals(Z.ZERO, r.pow(5).subtract(r).mod(mod));
    assertEquals(7L, r.mod(20));
    assertEquals(2L, r.mod(5));
  }

  public void testPeriodicPoints() {
    final HenselRoot root = HenselRoot.periodic(10, 1, Z.valueOf(3), 3, 2);
    final Z mod = Z.TEN.pow(45);
    final Z r = root.approximation(45);
    final Z other = r.modPow(3, mod).add(1).mod(mod);
    assertFalse(r.equals(other));
    assertEquals(r, other.modPow(3, mod).add(1).mod(mod));
  }
}
