package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a279.A279558;
import junit.framework.TestCase;

/**
 * Check the generating-tree states against explicit pattern occurrences.
 * @author Gregory Morse
 */
public class InversionGrowthTest extends TestCase {

  private interface Triple {
    boolean rejects(int[] prefix, int i, int j, int k);
  }

  private long count(final Triple rule, final int[] prefix, final int n) {
    if (n == prefix.length) {
      return 1;
    }
    long count = 0;
    for (int c = 0; c <= n; ++c) {
      prefix[n] = c;
      boolean ok = true;
      for (int j = 1; j < n && ok; ++j) {
        for (int i = 0; i < j && ok; ++i) {
          ok = !rule.rejects(prefix, i, j, n);
        }
      }
      if (ok) {
        count += count(rule, prefix, n + 1);
      }
    }
    return count;
  }

  private void check(final Sequence seq, final Triple rule) {
    for (int n = seq.getOffset(); n <= 8; ++n) {
      assertEquals("n=" + n, Z.valueOf(count(rule, new int[n], 0)), seq.next());
    }
  }

  public void testRepeatedLows() {
    check(new InversionSequenceRepeatedLows(false), (v, i, j, k) -> v[i] > v[j] && v[j] == v[k]);
    check(new InversionSequenceRepeatedLows(true), (v, i, j, k) -> v[i] >= v[j] && v[j] == v[k]);
  }

  public void testVincular() {
    check(new VincularInversionSequence(true), (v, i, j, k) -> i + 1 == j && v[i] > v[j] && v[j] == v[k]);
    check(new VincularInversionSequence(true), (v, i, j, k) -> i + 1 == j && v[i] > v[j] && v[i] == v[k]);
    check(new VincularInversionSequence(false), (v, i, j, k) -> j + 1 == k && v[j] < v[k] && v[k] < v[i]);
    check(new VincularInversionSequence(false), (v, i, j, k) -> j + 1 == k && v[k] < v[j] && v[j] < v[i]);
  }

  public void testDistinctMaxima() {
    check(new A279558(), (v, i, j, k) -> v[i] != v[j] && v[j] > v[k] && v[i] >= v[k]);
  }
}
