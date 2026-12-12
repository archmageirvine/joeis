package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.DescentSetPermutationSequence.Order;
import irvine.oeis.a337.A337126;
import irvine.oeis.a361.A361651;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Check descent-constrained counts against independent permutation enumeration.
 * @author Gregory Morse
 */
public class DescentSetPermutationSequenceTest extends TestCase {

  private int inversions(final int[] p) {
    int total = 0;
    for (int i = 1; i < p.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if (p[j] > p[i]) {
          ++total;
        }
      }
    }
    return total;
  }

  public void testPeriodicAndInversionDistribution() {
    final Sequence count = new DescentSetPermutationSequence(i -> (i & 1) == 1, false);
    final Sequence moment = new DescentSetPermutationSequence(i -> (i & 1) == 1, true);
    final Sequence distribution = new A337126();
    assertEquals(Z.ONE, count.next());
    assertEquals(Z.ZERO, moment.next());
    assertEquals(Z.ONE, distribution.next());
    for (int n = 1; n <= 8; ++n) {
      final int[] histogram = new int[n * (n - 1) / 2 + 1];
      final Permutation perm = new Permutation(n);
      int[] p;
      int expected = 0;
      int inv = 0;
      while ((p = perm.next()) != null) {
        boolean keep = true;
        for (int i = 1; i < n; ++i) {
          keep &= (p[i - 1] > p[i]) == ((i & 1) == 1);
        }
        if (keep) {
          ++expected;
          final int k = inversions(p);
          inv += k;
          ++histogram[k];
        }
      }
      assertEquals(Z.valueOf(expected), count.next());
      assertEquals(Z.valueOf(inv), moment.next());
      final int max = ((n - 1) * (n - 1) + 1) / 2;
      for (int k = 0; k <= max; ++k) {
        assertEquals(Z.valueOf(histogram[k]), distribution.next());
      }
    }
  }

  public void testAlternatingResidueClasses() {
    final A361651 seq = new A361651();
    for (int n = 1; n <= 7; ++n) {
      for (int k = 1; k <= n; ++k) {
        final Permutation perm = new Permutation(n);
        int[] p;
        int expected = 0;
        while ((p = perm.next()) != null) {
          boolean keep = true;
          for (int i = 0; i < n - k; ++i) {
            keep &= (p[i] < p[i + k]) == ((i / k & 1) == 0);
          }
          if (keep) {
            ++expected;
          }
        }
        assertEquals(Z.valueOf(expected), seq.count(n, k));
      }
    }
  }

  public void testSizeLexOrder() {
    final Sequence seq = new DescentSetPermutationSequence(Order.SIZE_LEX, false, false);
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n <= 6; ++n) {
      final int limit = 1 << (n - 1);
      final int[] counts = new int[limit];
      final Permutation perm = new Permutation(n);
      int[] p;
      while ((p = perm.next()) != null) {
        int reversedMask = 0;
        for (int i = 1; i < n; ++i) {
          reversedMask = 2 * reversedMask + (p[i - 1] > p[i] ? 1 : 0);
        }
        ++counts[reversedMask];
      }
      for (int size = 0; size < n; ++size) {
        for (int mask = limit - 1; mask >= 0; --mask) {
          if (Integer.bitCount(mask) == size) {
            assertEquals(Z.valueOf(counts[mask]), seq.next());
          }
        }
      }
    }
  }
}
