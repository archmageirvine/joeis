package irvine.math.partition;

import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check divisor inclusion and unordered factorization multiplicities.
 * @author Gregory Morse
 */
public class PrimeIndexDivisorsTest extends TestCase {

  public void testDivisors() {
    assertEquals(Z.ZERO, PrimeIndexDivisors.count(Z.ONE, Rule.RELATIVELY_PRIME, false));
    assertEquals(Z.ONE, PrimeIndexDivisors.maximum(Z.ONE, Rule.PAIRWISE));
    final Z n = Z.valueOf(36);
    // The pair of equal indices 2,2 is not coprime, while copies of 1 are.
    assertEquals(Z.valueOf(12), PrimeIndexDivisors.maximum(n, Rule.PAIRWISE));
    assertEquals(Z.THREE, PrimeIndexDivisors.count(n, Rule.COMMON_DIVISOR, true));
    assertEquals(Z.TWO, PrimeIndexDivisors.steps(n, Rule.PAIRWISE));
  }

  public void testFactorizations() {
    assertEquals(Z.ONE, PrimeIndexDivisors.factorizations(Z.ONE, Rule.PAIRWISE));
    assertEquals(Z.TWO, PrimeIndexDivisors.factorizations(Z.valueOf(9), Rule.COMMON_DIVISOR));
    // 12, 2*6, 3*4, and 2*2*3 are all allowed.
    assertEquals(Z.FOUR, PrimeIndexDivisors.factorizations(Z.valueOf(12), Rule.PAIRWISE));
    assertEquals(Z.THREE, PrimeIndexDivisors.factorizations(Z.valueOf(8), Rule.RELATIVELY_PRIME));
  }
}
