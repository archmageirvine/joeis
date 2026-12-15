package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a402.A402466;
import irvine.oeis.a402.A402467;
import junit.framework.TestCase;

/**
 * Tests the corresponding classes by enumerating loopless digraphs.
 * @author Gregory Morse
 */
public class BoundedIndegreeTest extends TestCase {

  private void check(final int n, final int bound, final Sequence... seq) {
    final int[] counts = new int[seq.length];
    final int all = (1 << n) - 1;
    for (int mask = 0; mask < 1 << (n * (n - 1)); ++mask) {
      final int[] in = new int[n];
      final int[] out = new int[n];
      final int[] weak = new int[n];
      int bit = 1;
      for (int i = 0; i < n; ++i) {
        weak[i] |= 1 << i;
        for (int j = 0; j < n; ++j) {
          if (i != j) {
            if ((mask & bit) != 0) {
              in[j] |= 1 << i;
              out[i] |= 1 << j;
              weak[i] |= 1 << j;
              weak[j] |= 1 << i;
            }
            bit <<= 1;
          }
        }
      }
      int sources = 0;
      int sinks = 0;
      boolean valid = true;
      boolean covered = false;
      for (int i = 0; i < n; ++i) {
        valid &= Integer.bitCount(in[i]) <= bound;
        sources += in[i] == 0 ? 1 : 0;
        sinks += out[i] == 0 ? 1 : 0;
        for (int j = 0; j < n; ++j) {
          covered |= (out[i] & (1 << j)) != 0 && in[j] == (in[i] | (1 << i));
        }
      }
      if (!valid) {
        continue;
      }
      for (int j = 0; j < n; ++j) {
        for (int i = 0; i < n; ++i) {
          if ((out[i] & (1 << j)) != 0) {
            out[i] |= out[j];
          }
          if ((weak[i] & (1 << j)) != 0) {
            weak[i] |= weak[j];
          }
        }
      }
      boolean dag = true;
      int roots = 0;
      for (int i = 0; i < n; ++i) {
        dag &= (out[i] & (1 << i)) == 0;
        roots += (out[i] | (1 << i)) == all ? 1 : 0;
      }
      counts[0] += roots == n ? 1 : 0;
      counts[1] += roots > 0 ? 1 : 0;
      counts[2] += weak[0] == all && Integer.bitCount(mask) == n - 1 ? 1 : 0;
      if (bound == 3) {
        counts[3] += dag && sources == 1 && sinks == 1 ? 1 : 0;
        counts[4] += dag && !covered ? 1 : 0;
      }
    }
    for (int i = 0; i < seq.length; ++i) {
      assertEquals(Z.valueOf(counts[i]), seq[i].next());
    }
  }

  public void testGraphs() {
    final Sequence[] two = {new BoundedIndegreeDigraphs(2, true), new BoundedIndegreeDigraphs(2, false), new BoundedIndegreePolytrees(2)};
    final Sequence[] three = {new BoundedIndegreeDigraphs(3, true), new BoundedIndegreeDigraphs(3, false), new BoundedIndegreePolytrees(3), new A402466(), new A402467()};
    assertEquals(Z.ONE, three[4].next());
    for (int n = 1; n <= 4; ++n) {
      check(n, 2, two);
      check(n, 3, three);
    }
  }
}
