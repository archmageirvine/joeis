package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the zero-sum row energy count.
 * @author Gregory Morse
 */
public class ZeroSumRowEnergySequenceTest extends TestCase {

  private void rows(final List<Integer> costs, final int left, final int least, final int maximum,
                    final int sum, final int energy, final int limit) {
    if (left == 0) {
      if (sum == 0 && energy <= limit) {
        costs.add(energy);
      }
    } else {
      for (int v = least; v <= maximum; ++v) {
        rows(costs, left - 1, v, maximum, sum + v, energy + v * v, limit);
      }
    }
  }

  private long matrices(final List<Integer> costs, final int left, final int first, final int limit) {
    if (left == 0) {
      return 1;
    }
    long count = 0;
    for (int k = first; k < costs.size(); ++k) {
      if (costs.get(k) <= limit) {
        count += matrices(costs, left - 1, k, limit - costs.get(k));
      }
    }
    return count;
  }

  private void check(final int height, final int width) {
    final Sequence seq = new ZeroSumRowEnergySequence(height, width);
    for (int n = 1; n <= 6; ++n) {
      final List<Integer> costs = new ArrayList<>();
      final int limit = 2 * n * n;
      rows(costs, width, -2 * n, 2 * n, 0, 0, limit);
      assertEquals(Z.valueOf(matrices(costs, height, 0, limit)), seq.next());
    }
  }

  public void testPairs() {
    check(5, 2);
  }

  public void testTriples() {
    check(4, 3);
  }
}
