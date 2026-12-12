package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests for filtered Pell and 3-Fibonacci period zero counts.
 * @author Gregory Morse
 */
public class A309580Test extends TestCase {

  private static int zeroCount(final int k, final int n) {
    final int start = 1 % n;
    int a = 0;
    int b = start;
    int count = 0;
    do {
      if (a == 0) {
        ++count;
      }
      final int c = (k * b + a) % n;
      a = b;
      b = c;
    } while (a != 0 || b != start);
    return count;
  }

  private static void check(final Sequence seq, final int k, final int zeros, final boolean prime) {
    for (int n = 1; n <= 200; ++n) {
      final Z value = Z.valueOf(n);
      if ((!prime || value.isProbablePrime()) && zeroCount(k, n) == zeros) {
        assertEquals(value, seq.next());
      }
    }
  }

  public void testFilters() {
    check(new A309580(), 2, 1, true);
    check(new A309581(), 2, 2, true);
    check(new A309583(), 2, 1, false);
    check(new A309584(), 2, 2, false);
    check(new A309585(), 2, 4, false);
    check(new A309586(), 3, 1, true);
    check(new A309587(), 3, 2, true);
    check(new A309588(), 3, 4, true);
    check(new A309591(), 3, 1, false);
    check(new A309592(), 3, 2, false);
    check(new A309593(), 3, 4, false);
  }
}
