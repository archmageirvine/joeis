package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test solid tableaux over hook shapes.
 * @author Gregory Morse
 */
public class SolidTableauHookTest extends TestCase {

  public void testFlat() {
    for (int k = 1; k <= 6; ++k) {
      final int[] rows = new int[k];
      for (int n = 1; n <= 6; ++n) {
        Arrays.fill(rows, n);
        assertEquals(IntegerPartition.numStandardYoungTableaux(rows), SolidTableauHook.count(n, k - 1, 0));
      }
    }
  }

  public void testArms() {
    for (int i = 1; i < 5; ++i) {
      for (int j = 1; j < 5; ++j) {
        assertEquals(SolidTableauHook.count(3, i, j), SolidTableauHook.count(3, j, i));
      }
    }
    assertEquals(Z.valueOf(936), SolidTableauHook.count(2, 2, 2));
  }
}
