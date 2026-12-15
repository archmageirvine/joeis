package irvine.oeis;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.a000.A000578;
import junit.framework.TestCase;

/**
 * Test fixed-size subset sums against exhaustive subset enumeration.
 * @author Gregory Morse
 */
public class FixedSubsetSumsTest extends TestCase {

  public void testCubes() {
    for (int k = 1; k <= 6; ++k) {
      final TreeSet<Integer> sums = new TreeSet<>();
      for (int mask = 1; mask < 1 << 12; ++mask) {
        if (Integer.bitCount(mask) == k) {
          int sum = 0;
          for (int i = 0; i < 12; ++i) {
            if ((mask & (1 << i)) != 0) {
              sum += i * i * i;
            }
          }
          if (sum < 12 * 12 * 12) {
            sums.add(sum);
          }
        }
      }
      final Sequence seq = new FixedSubsetSums(1, new A000578(), k);
      for (final int n : sums) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }
}
