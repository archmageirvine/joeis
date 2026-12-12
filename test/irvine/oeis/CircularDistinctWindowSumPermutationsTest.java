package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a040.A040018;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Check cyclic window counts against a literal permutation enumeration.
 * @author Gregory Morse
 */
public class CircularDistinctWindowSumPermutationsTest extends TestCase {

  private long brute(final int size, final int width) {
    final Permutation perm = new Permutation(size);
    long count = 0;
    int[] p;
    while ((p = perm.next()) != null) {
      final Set<Integer> sums = new HashSet<>();
      for (int a = 0; a < size; ++a) {
        int sum = 0;
        for (int k = 0; k < width; ++k) {
          sum += p[(a + k) % size];
        }
        sums.add(sum);
      }
      if (sums.size() == size) {
        ++count;
      }
    }
    assertEquals(0, count % (2 * size));
    return count / (2 * size);
  }

  public void testBrute() {
    for (int width = 3; width <= 5; ++width) {
      final Sequence seq = new CircularDistinctWindowSumPermutations(width);
      for (int size = width + 1; size <= 8; ++size) {
        assertEquals(Z.valueOf(brute(size, width)), seq.next());
      }
    }
  }

  public void testAdjacent() {
    final Sequence ref = new A040018();
    final Sequence seq = new CircularDistinctWindowSumPermutations(2);
    for (int n = 3; n <= 9; ++n) {
      assertEquals(ref.next(), seq.next());
    }
  }
}
