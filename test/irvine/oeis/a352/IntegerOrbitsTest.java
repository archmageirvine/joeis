package irvine.oeis.a352;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a248.A248218;
import junit.framework.TestCase;

/**
 * Check the modular orbit and digit-product counts by direct simulation.
 * @author Gregory Morse
 */
public class IntegerOrbitsTest extends TestCase {

  public void testPeriod() {
    final A248218 sequence = new A248218();
    for (int n = 1; n <= 1024; ++n) {
      final int[] seen = new int[n];
      Arrays.fill(seen, -1);
      int x = 0;
      int k = 0;
      while (seen[x] == -1) {
        seen[x] = k++;
        x = (x * x + 1) % n;
      }
      assertEquals(k - seen[x], sequence.next().intValueExact());
    }
  }

  public void testDigitProduct() {
    final A352172 sequence = new A352172();
    for (int n = 1; n <= 1800; ++n) {
      long prod = 1;
      for (final char c : Integer.toString(n).toCharArray()) {
        if (c != '0') {
          prod *= c - '0';
        }
      }
      assertEquals(prod * prod * prod, sequence.next().longValueExact());
    }
    assertFalse(A352172.reachesOne(Z.ONE, 2));
    assertFalse(A352172.reachesOne(Z.valueOf(25), 1));
    assertTrue(A352172.reachesOne(Z.valueOf(25), 2));
    assertFalse(A352172.reachesOne(Z.valueOf(25), 3));
  }
}
