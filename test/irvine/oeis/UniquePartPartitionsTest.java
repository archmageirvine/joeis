package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.predicate.Predicates;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class UniquePartPartitionsTest extends TestCase {

  public void testPrimeParts() {
    for (final boolean repeat : new boolean[] {false, true}) {
      final Sequence seq = new UniquePartPartitions(1, false, repeat, Predicates.PRIME::is);
      for (int n = 1; n <= 24; ++n) {
        assertEquals(IntegerPartition.count(n, p -> {
          int prime = 0;
          for (final int v : p) {
            if (Predicates.PRIME.is(v)) {
              if (prime != 0 && (!repeat || prime != v)) {
                return false;
              }
              prime = v;
            }
          }
          return prime != 0;
        }), seq.next());
      }
    }
  }
}
