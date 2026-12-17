package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.MultisetPartitions.Part;
import irvine.oeis.MultisetPartitions.Weight;
import junit.framework.TestCase;

/**
 * Test multiset partitions in the cases of distinct and identical letters.
 * @author Gregory Morse
 */
public class MultisetPartitionsTest extends TestCase {

  public void testDistinct() {
    final int[] p = {1, 1, 1, 1, 1};
    // Bell number and ordinary partition number, respectively.
    assertEquals(Z.valueOf(52), new MultisetPartitions(Part.SET, Weight.STRICT, false).count(p));
    assertEquals(Z.valueOf(7), new MultisetPartitions(Part.SET, Weight.STRICT, true).count(p));
    assertEquals(Z.valueOf(15), new MultisetPartitions(Part.EDGE, Weight.ORDINARY, false).count(new int[] {1, 1, 1, 1, 1, 1}));
  }

  public void testIdentical() {
    final int[] p = {5};
    assertEquals(Z.valueOf(7), new MultisetPartitions(Part.ANY, Weight.ORDINARY, false).count(p));
    assertEquals(Z.THREE, new MultisetPartitions(Part.ANY, Weight.STRICT, false).count(p));
    assertEquals(Z.ZERO, new MultisetPartitions(Part.MIXED, Weight.ORDINARY, false).count(p));
  }
}
