package irvine.oeis;

import java.util.Arrays;

import junit.framework.TestCase;

/**
 * Test statistics on multisets of prime indices.
 * @author Gregory Morse
 */
public class PrimeIndexPredicateSequenceTest extends TestCase {

  public void testRuns() {
    final int[] p = {5, 3, 3, 1};
    assertEquals("[1, 6, 5]", Arrays.toString(PrimeIndexPredicateSequence.runSums(p)));
    assertEquals(3, PrimeIndexPredicateSequence.mode(p));
    assertEquals(6, PrimeIndexPredicateSequence.median2(p));
    assertEquals(15, PrimeIndexPredicateSequence.alternateProduct(p, 0));
  }

  public void testSums() {
    assertTrue(PrimeIndexPredicateSequence.possible(new int[] {7, 5, 3}, 1));
    assertFalse(PrimeIndexPredicateSequence.possible(new int[] {7, 5, 3}, 2));
    assertFalse(PrimeIndexPredicateSequence.possible(new int[] {7, 7, 2}, 1));
    assertTrue(PrimeIndexPredicateSequence.increasing(new int[] {7, 3, 1}, 0, 0, true));
    assertFalse(PrimeIndexPredicateSequence.increasing(new int[] {7, 2, 1}, 0, 0, true));
  }
}
