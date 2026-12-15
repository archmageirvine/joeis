package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.MultisetWindowSequence.Condition;
import junit.framework.TestCase;

/**
 * Test multiset constraints on binary words.
 * @author Gregory Morse
 */
public class MultisetWindowSequenceTest extends TestCase {

  public void testPairs() {
    // Every four-letter block must have even weight, so extensions are unique.
    final Sequence seq = new MultisetWindowSequence(2, 4, Condition.PAIRS, 0, true);
    for (int k = 0; k < 10; ++k) {
      assertEquals(Z.EIGHT, seq.next());
    }
    assertEquals(Z.valueOf(22), new MultisetWindowSequence(2, 6, Condition.THREE_PAIRS, 0, true).next());
  }

  public void testSplits() {
    // An equal-sum split into triples exists exactly at even weights.
    assertEquals(Z.valueOf(32), new MultisetWindowSequence(2, 6, Condition.MEAN, 3, true).next());
    // Strict separation at position two leaves exactly two zeros.
    assertEquals(Z.TEN, new MultisetWindowSequence(2, 5, Condition.TIE, 2, false).next());
  }
}
