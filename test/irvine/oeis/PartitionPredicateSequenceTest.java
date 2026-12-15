package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for multiplicity and separator predicates.
 * @author Gregory Morse
 */
public class PartitionPredicateSequenceTest extends TestCase {

  public void testRuns() {
    final int[] p = {6, 6, 4, 3, 3, 3, 1};
    assertEquals(1, PartitionPredicateSequence.multiplicity(p, false));
    assertEquals(3, PartitionPredicateSequence.multiplicity(p, true));
    assertEquals(-16, PartitionPredicateSequence.balance(p));
    assertTrue(PartitionPredicateSequence.hasMultiplicity(p, 3));
    assertFalse(PartitionPredicateSequence.hasMultiplicity(p, 6));
    assertTrue(PartitionPredicateSequence.separates(p, 3, 0));
    assertFalse(PartitionPredicateSequence.separates(p, 3, 2));
  }

  public void testDistinct() {
    final Sequence s = new PartitionPredicateSequence(0, true, p -> PartitionPredicateSequence.multiplicity(p, true) == 1);
    for (final int count : new int[] {1, 1, 1, 2, 2, 3, 4, 5, 6, 8, 10}) {
      assertEquals(Z.valueOf(count), s.next());
    }
  }
}
