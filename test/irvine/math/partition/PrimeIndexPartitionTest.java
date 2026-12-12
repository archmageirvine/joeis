package irvine.math.partition;

import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks index calculations and the separate conventions for repeated parts.
 * @author Gregory Morse
 */
public class PrimeIndexPartitionTest extends TestCase {

  public void testEmptyAndMultiplicity() {
    final PrimeIndexPartition empty = new PrimeIndexPartition(Z.ONE);
    assertEquals(0, empty.length());
    assertEquals(Z.ZERO, empty.weight());
    assertEquals(Z.ZERO, empty.gcd(0));
    assertTrue(empty.separable());
    final PrimeIndexPartition repeated = new PrimeIndexPartition(Z.valueOf(72));
    assertEquals(5, repeated.length());
    assertEquals(2, repeated.distinct());
    assertEquals(Z.SEVEN, repeated.weight());
    assertEquals(1, repeated.multiplicityGcd());
    assertTrue(repeated.separable());
    assertFalse(repeated.uniform());
    assertFalse(repeated.pairs(Relation.COPRIME, false, false));
    assertTrue(repeated.pairs(Relation.COPRIME, true, false));
    assertTrue(repeated.pairs(Relation.DIVIDES, false, true));
    assertFalse(new PrimeIndexPartition(Z.EIGHT).separable());
  }

  public void testDistinctPairs() {
    final PrimeIndexPartition parts = new PrimeIndexPartition(Z.valueOf(105));
    assertEquals(Z.NINE, parts.weight());
    assertEquals(Z.ONE, parts.gcd(0));
    assertEquals(Z.THREE, parts.parityGcd(true));
    assertEquals(Z.ONE, parts.parityGcd(false));
    assertTrue(parts.pairs(Relation.COPRIME, false, true));
    assertFalse(parts.pairs(Relation.COPRIME, false, false));
    assertTrue(parts.pairs(Relation.INDIVISIBLE, true, true));
    assertFalse(parts.pairs(Relation.INDIVISIBLE, true, false));
  }
}
