package irvine.math.group;

import java.util.Arrays;
import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for ordered and unordered enumerations of primitive roots.
 * @author Gregory Morse
 */
public class PrimitiveRootsTest extends TestCase {

  public void testExplicitOrder() {
    for (int n = 2; n <= 80; ++n) {
      final int modulus = n;
      final IntegersModMul group = new IntegersModMul(n);
      final Z order = group.size();
      final long[] expected = LongStream.range(1, n)
        .filter(r -> Functions.GCD.l(r, modulus) == 1 && group.order(Z.valueOf(r)).equals(order)).toArray();
      final PrimitiveRoots roots = new PrimitiveRoots(n);
      assertEquals(expected.length, roots.count());
      assertTrue(Arrays.equals(expected, roots.sorted(r -> true)));
      for (int r = 1; r < n; ++r) {
        assertEquals(Arrays.binarySearch(expected, r) >= 0, roots.contains(r));
      }
    }
    assertEquals(0, new PrimitiveRoots(1).count());
    assertEquals(0, new PrimitiveRoots(0).count());
  }
}
