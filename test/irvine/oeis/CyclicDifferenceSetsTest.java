package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class CyclicDifferenceSetsTest extends TestCase {

  private void check(final Sequence seq, final int v, final int k, final int lambda) {
    final int[] set = new int[k];
    for (int i = 0; i < k; ++i) {
      set[i] = seq.next().intValueExact();
      assertTrue(set[i] >= 0 && set[i] < v);
      assertTrue(i == 0 || set[i] > set[i - 1]);
    }
    assertNull(seq.next());
    final int[] counts = new int[v];
    for (final int x : set) {
      for (final int y : set) {
        ++counts[(x + v - y) % v];
      }
    }
    for (int i = 1; i < v; ++i) {
      assertEquals(lambda, counts[i]);
    }
  }

  public void testDifferences() {
    check(new irvine.oeis.a095.A095028(), 11, 5, 2);
    check(new irvine.oeis.a095.A095029(), 21, 5, 1);
    check(new irvine.oeis.a095.A095030(), 31, 6, 1);
    check(new irvine.oeis.a095.A095031(), 15, 7, 3);
    check(new irvine.oeis.a095.A095032(), 57, 8, 1);
    check(new irvine.oeis.a095.A095033(), 19, 9, 4);
    check(new irvine.oeis.a095.A095034(), 37, 9, 2);
    check(new irvine.oeis.a095.A095035(), 73, 9, 1);
    check(new irvine.oeis.a095.A095036(), 91, 10, 1);
    check(new irvine.oeis.a095.A095037(), 23, 11, 5);
    check(new irvine.oeis.a095.A095038(), 133, 12, 1);
    check(new irvine.oeis.a095.A095039(), 40, 13, 4);
    check(new irvine.oeis.a095.A095040(), 183, 14, 1);
    check(new irvine.oeis.a095.A095041(), 31, 15, 7);
    check(new irvine.oeis.a095.A095042(), 31, 15, 7);
    check(new irvine.oeis.a095.A095043(), 35, 17, 8);
    check(new irvine.oeis.a095.A095044(), 273, 17, 1);
    check(new irvine.oeis.a095.A095045(), 307, 18, 1);
    check(new irvine.oeis.a095.A095046(), 381, 20, 1);
    check(new irvine.oeis.a095.A095047(), 107, 53, 26);
  }
}
