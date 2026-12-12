package irvine.oeis;

import irvine.math.Josephus;
import irvine.math.z.Z;
import irvine.oeis.a000.A000960;
import irvine.oeis.a088.A088443;
import irvine.oeis.a090.A090569;
import irvine.oeis.a112.A112564;
import irvine.oeis.a247.A247105;
import irvine.oeis.a272.A272800;
import irvine.oeis.a321.A321781;
import junit.framework.TestCase;

/**
 * Tests of the follow-through Josephus generators.
 * @author Gregory Morse
 */
public class JosephusFollowthroughTest extends TestCase {

  public void testSpellingPositions() {
    for (final boolean first : new boolean[] {true, false}) {
      final SpellingJosephus schedule = new SpellingJosephus(first);
      for (int n = 1; n <= 151; ++n) {
        final int j = Josephus.eliminated(n, n, schedule) - 1;
        for (int i = 0; i < n; ++i) {
          assertEquals(i == j, schedule.survives(n, i));
        }
      }
    }
  }

  public void testWraps() {
    for (int step = 2; step <= 7; ++step) {
      final FixedJosephusPositions first = new FixedJosephusPositions(step, true);
      final FixedJosephusPositions last = new FixedJosephusPositions(step, false);
      long r = 0;
      for (int n = 1; n <= 9000; ++n) {
        r = (r + step) % n;
        if (r == 0) {
          assertEquals(Z.valueOf(n), first.next());
        }
        if (r == n - 1) {
          assertEquals(Z.valueOf(n), last.next());
        }
      }
    }
  }

  public void testSwitchback() {
    final Sequence known = new A090569();
    for (int n = 1; n <= 399; ++n) {
      final int[] row = A088443.eliminationOrder(n, 2);
      assertEquals(known.next(), Z.valueOf(row[n - 1]));
    }
  }

  public void testSieves() {
    final A112564 table = new A112564();
    final Sequence original = new A000960();
    final Sequence repeated = new A247105();
    final A272800 stages = new A272800();
    for (int n = 0; n < 100; ++n) {
      final Z expected = original.next();
      assertEquals(expected, table.matrixElement(2, n));
      assertEquals(Z.ZERO, stages.a(expected));
    }
    for (int c = 2; c <= 16; ++c) {
      for (int n = 0; n <= 45; ++n) {
        Z rank = Z.valueOf(n);
        for (int k = n; k > 0; --k) {
          rank = rank.add(rank.divide(k).multiply(c - 1L));
        }
        assertEquals(rank.add(1), table.matrixElement(c, n));
      }
    }
    final int[] nums = new int[30000];
    for (int i = 0; i < nums.length; ++i) {
      nums[i] = i + 1;
    }
    int length = nums.length;
    for (int k = 2; k <= 8; ++k) {
      for (int pass = 0; pass < k; ++pass) {
        int j = 0;
        for (int i = 0; i < length; ++i) {
          if ((i + 1) % k != 0) {
            nums[j++] = nums[i];
          }
        }
        length = j;
      }
    }
    assertTrue(length >= 8);
    for (int n = 0; n < 8; ++n) {
      assertEquals(Z.valueOf(nums[n]), repeated.next());
    }
  }

  public void testMinimumSteps() {
    for (int n = 2; n <= 25; ++n) {
      final Z[] steps = A321781.minimumSteps(n, 2);
      final long[] first = new long[n];
      int remaining = n;
      for (int k = 2; remaining > 0; ++k) {
        final int step = k;
        final int p = Josephus.eliminated(n, n, j -> step) - 1;
        if (first[p] == 0) {
          first[p] = k;
          --remaining;
        }
      }
      for (int i = 0; i < n; ++i) {
        assertEquals(Z.valueOf(first[i]), steps[i]);
      }
    }
  }
}
