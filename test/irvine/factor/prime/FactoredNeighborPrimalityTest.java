package irvine.factor.prime;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check both exact certificate paths above the stock exact-test limit.
 * @author Gregory Morse
 */
public class FactoredNeighborPrimalityTest extends TestCase {

  public void testMinusOneNeighbor() {
    final FactoredNeighborPrimality test = new FactoredNeighborPrimality(Z.ONE.shiftLeft(32), 2);
    // Both neighboring-prime fixtures were checked independently with
    // the deterministic Miller-Rabin bases for unsigned 64-bit inputs.
    assertTrue(test.isPrime(Z.valueOf(4724464055664771073L), true));
    assertFalse(test.isPrime(Z.ONE.shiftLeft(64).add(1), true));
  }

  public void testPlusOneNeighbor() {
    final FactoredNeighborPrimality even = new FactoredNeighborPrimality(Z.ONE.shiftLeft(32), 2);
    assertTrue(even.isPrime(Z.valueOf(4724464248938299391L), false)); // n = 3 (mod 4)
    assertFalse(even.isPrime(Z.ONE.shiftLeft(64).subtract(1), false));
    final FactoredNeighborPrimality odd = new FactoredNeighborPrimality(Z.THREE.pow(20), 3);
    assertTrue(odd.isPrime(Z.valueOf(5230177068729109733L), false)); // n = 1 (mod 4)
  }

  public void testIncompleteFactorization() {
    try {
      new FactoredNeighborPrimality(Z.SIX, 2);
      fail();
    } catch (final IllegalArgumentException expected) {
      assertEquals("Incomplete factorization", expected.getMessage());
    }
  }
}
