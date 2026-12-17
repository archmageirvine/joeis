package irvine.oeis;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class DivisorChoicePartitionsTest extends TestCase {

  public void testRunSums() {
    final Sequence any = new DivisorChoicePartitions(false, 1, DivisorChoicePartitions.Mode.ANY);
    final Sequence unique = new DivisorChoicePartitions(false, 1, DivisorChoicePartitions.Mode.UNIQUE);
    final Sequence multiple = new DivisorChoicePartitions(false, 1, DivisorChoicePartitions.Mode.MULTIPLE);
    for (int n = 0; n <= 20; ++n) {
      final Z count = any.next();
      assertEquals(count, unique.next().add(multiple.next()));
      if (n > 0) {
        final Set<String> sets = new HashSet<>();
        final IntegerPartition part = new IntegerPartition(n);
        int[] p;
        while ((p = part.next()) != null) {
          final int[] sums = PrimeIndexPredicateSequence.runSums(p);
          Arrays.sort(sums);
          sets.add(Arrays.toString(sums));
        }
        assertEquals(Z.valueOf(sets.size()), count);
      }
    }
  }
}
