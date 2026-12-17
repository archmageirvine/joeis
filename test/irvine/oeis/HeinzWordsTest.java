package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Test multiset word statistics against direct permutation enumeration.
 * @author Gregory Morse
 */
public class HeinzWordsTest extends TestCase {

  public void testPairs() {
    final int[] p = {3, 2, 1};
    final int[] counts = new int[6];
    int growth = 0;
    final Permutation perm = new Permutation(new int[] {1, 1, 1, 2, 2, 3});
    int[] w;
    while ((w = perm.next()) != null) {
      int equal = 0;
      int max = 0;
      boolean valid = true;
      for (int i = 0; i < w.length; ++i) {
        if (i > 0 && w[i] == w[i - 1]) {
          ++equal;
        }
        valid &= w[i] <= max + 1;
        max = Math.max(max, w[i]);
      }
      ++counts[equal];
      if (valid) {
        ++growth;
      }
    }
    assertTrue(Arrays.equals(ZUtils.toZ(counts), HeinzWords.pairs(p, true)));
    assertEquals(Z.valueOf(growth), HeinzWords.restrictedGrowth(p));
  }

  public void testPeriodic() {
    final int[] p = {2, 2};
    assertEquals(Z.TWO, HeinzWords.necklaces(p, false));
    assertEquals(Z.ONE, HeinzWords.necklaces(p, true));
    assertEquals(Z.valueOf(4), HeinzWords.equalRuns(p));
  }
}
