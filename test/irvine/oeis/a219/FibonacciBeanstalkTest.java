package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Check the beanstalk level views by following each small branch.
 * @author Gregory Morse
 */
public class FibonacciBeanstalkTest extends TestCase {

  private int depth(final int entry) {
    int n = entry;
    int level = 0;
    while (n > 0) {
      n -= Zeckendorf.encode(Z.valueOf(n)).bitCount();
      ++level;
    }
    return level;
  }

  public void testLevelBounds() {
    final Sequence first = new A219643();
    final Sequence width = new A219644();
    final Sequence last = new A219645();
    int n = 0;
    for (int level = 0; level < 120; ++level) {
      final int start = n;
      while (depth(n) == level) {
        ++n;
      }
      assertTrue(n > start);
      assertEquals(Z.valueOf(start), first.next());
      assertEquals(Z.valueOf(n - start), width.next());
      assertEquals(Z.valueOf(n - 1), last.next());
    }
  }

  public void testPartialSumsAndRowEnds() {
    final Sequence sum = new A219646();
    final Sequence ends = new A219647();
    long total = 0;
    for (int n = 0; n < 180; ++n) {
      total += depth(n);
      assertEquals(Z.valueOf(total), sum.next());
      assertEquals(Z.valueOf(total + n), ends.next());
    }
  }
}
