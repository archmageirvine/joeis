package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a179.A179016;
import irvine.oeis.a213.A213709;
import irvine.oeis.a218.A218542;
import irvine.oeis.a218.A218543;
import irvine.oeis.a255.A255056;
import irvine.oeis.a255.A255066;
import irvine.oeis.a255.A255071;
import irvine.oeis.a255.A255122;
import irvine.oeis.a255.A255125;
import irvine.oeis.a255.A255126;
import junit.framework.TestCase;

/**
 * Tests for the anchor and block decompositions of binary descents.
 * @author Gregory Morse
 */
public class BinaryBeanstalkTest extends TestCase {

  private static void check(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testRunDescent() {
    final Sequence steps = new A255071();
    final Sequence mod0 = new A255125();
    final Sequence mod2 = new A255126();
    assertEquals(Z.ONE, mod0.next());
    assertEquals(Z.ZERO, mod2.next());
    for (int k = 1; k <= 15; ++k) {
      int n = (1 << (k + 1)) - 2;
      final int stop = (1 << k) - 2;
      int count0 = 0;
      int count2 = 0;
      while (n > stop) {
        if ((n & 3) == 0) {
          ++count0;
        } else {
          ++count2;
        }
        n -= Integer.bitCount(n ^ (n >>> 1));
      }
      assertEquals(stop, n);
      assertEquals(Z.valueOf(count0 + count2), steps.next());
      assertEquals(Z.valueOf(count0), mod0.next());
      assertEquals(Z.valueOf(count2), mod2.next());
    }
  }

  public void testPopulationDescent() {
    final Sequence steps = new A213709();
    final Sequence even = new A218542();
    final Sequence odd = new A218543();
    for (int k = 0; k <= 15; ++k) {
      int n = (1 << (k + 1)) - 1;
      final int stop = (1 << k) - 1;
      int count0 = 0;
      int count1 = 0;
      while (n > stop) {
        n -= Integer.bitCount(n);
        if ((n & 1) == 0) {
          ++count0;
        } else {
          ++count1;
        }
      }
      assertEquals(stop, n);
      assertEquals(Z.valueOf(count0 + count1), steps.next());
      assertEquals(Z.valueOf(count0), even.next());
      assertEquals(Z.valueOf(count1), odd.next());
    }
  }

  public void testAnchors() {
    check(new A179016(), 0, 1, 3, 4, 7, 8, 11, 15);
    check(new A255056(), 0, 2, 4, 6, 10, 12, 14, 18);
    check(new A255066(), 0, 2, 6, 4, 14, 12, 10);
  }

  public void testReversal() {
    check(new A255122(), 0, 1, 3, 2, 6, 5, 4, 11, 10, 9, 8, 7);
  }
}
