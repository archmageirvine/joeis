package irvine.math.partition;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for fast coefficient extraction from the restricted-partition product.
 * @author Gregory Morse
 */
public class RestrictedPartitionCoefficientTest extends TestCase {

  public void testCoefficientAgainstDynamicProgramming() {
    final int limit = 8256;
    final Z[] expected = new Z[limit + 1];
    Arrays.fill(expected, Z.ZERO);
    expected[0] = Z.ONE;
    for (int j = 1; j <= 10; ++j) {
      for (int k = j; k <= limit; ++k) {
        expected[k] = expected[k].add(expected[k - j]);
      }
      for (int k = 0; k <= limit; k += 127) {
        assertEquals(expected[k], RestrictedPartitionCoefficient.count(Z.valueOf(k), j));
      }
    }
  }

  public void testLargeAndZeroIndex() {
    final Z n = Z.TEN.pow(100).add(3);
    assertEquals(n.divide2().add(1), RestrictedPartitionCoefficient.count(n, 2));
    assertEquals(Z.ZERO, RestrictedPartitionCoefficient.count(Z.NEG_ONE, 4));
    assertEquals(Z.ONE, RestrictedPartitionCoefficient.count(Z.ZERO, 0));
    assertEquals(Z.ZERO, RestrictedPartitionCoefficient.count(Z.ONE, 0));
  }
}
