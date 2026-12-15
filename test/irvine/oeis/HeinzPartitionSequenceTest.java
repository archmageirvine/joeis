package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the conversion from Heinz numbers and subsequence filtering.
 * @author Gregory Morse
 */
public class HeinzPartitionSequenceTest extends TestCase {

  public void testPartition() {
    assertEquals("[2, 1, 1]", Arrays.toString(HeinzPartitionSequence.partition(12)));
    assertEquals("[4, 2, 1]", Arrays.toString(HeinzPartitionSequence.partition(42)));
  }

  public void testFilter() {
    final Sequence s = new HeinzPartitionSequence(true, p -> p.length == 2);
    assertEquals(Z.ONE, s.next());
    assertEquals(Z.FOUR, s.next());
    assertEquals(Z.SIX, s.next());
  }
}
