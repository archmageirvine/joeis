package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a371.CollatzBinaryExpansion;
import junit.framework.TestCase;

/**
 * Check the compressed orbit against expanded bits and explicit odd preimages.
 * @author Gregory Morse
 */
public class CollatzBinaryExpansionTest extends TestCase {

  private static Z literal(final Z n) {
    final String s = n.multiply(3).add(1).toString(2);
    final int zeros = s.length() - s.lastIndexOf('1') - 1;
    return new Z(s.substring(0, s.length() - zeros) + "01".repeat(zeros), 2);
  }

  private static int stern(final int n) {
    if (n < 2) {
      return n;
    }
    return (n & 1) == 0 ? stern(n / 2) : stern(n / 2) + stern(n / 2 + 1);
  }

  public void testSternIndices() {
    int lo = 1;
    int hi = 1;
    for (int n = 1; n <= 14; ++n) {
      final int k = CollatzBinaryExpansion.stern(n).intValueExact();
      assertEquals(hi, stern(k));
      assertEquals(lo, stern(k + 1));
      final int t = lo;
      lo = hi;
      hi += t;
    }
  }

  public void testOddPreimages() {
    final int[] count = new int[3501];
    for (int k = 1; k < count.length; k += 2) {
      final Z y = literal(Z.valueOf(k));
      if (y.compareTo(Z.valueOf(count.length)) < 0) {
        ++count[y.intValueExact()];
      }
    }
    for (int k = 0; k < count.length; ++k) {
      assertEquals(count[k], CollatzBinaryExpansion.oddPreimages(k));
    }
  }

  public void testExpandedOrbit() {
    for (int seed = 1; seed <= 27; seed += 2) {
      Z n = Z.valueOf(seed);
      final CollatzBinaryExpansion orbit = new CollatzBinaryExpansion(n);
      for (int k = 0; k < 7; ++k) {
        assertEquals(n, orbit.value());
        assertEquals(Z.valueOf(n.bitLength() - 1), orbit.log2());
        final Z m = n.multiply(3).add(1);
        assertEquals(Z.valueOf(m.getLowestSetBit()), orbit.valuation());
        final Z marker = CollatzBinaryExpansion.stern(n.bitLength());
        assertEquals(n.xor(marker), orbit.xor());
        assertEquals(Z.valueOf(n.xor(marker).bitCount()), orbit.xorWeight());
        assertEquals(n.subtract(marker), orbit.difference());
        final Z next = literal(n);
        int markers = 0;
        for (int b = n.bitLength(); b <= next.bitLength(); ++b) {
          final Z s = CollatzBinaryExpansion.stern(b);
          if (s.compareTo(n) >= 0 && s.compareTo(next) <= 0) {
            ++markers;
          }
        }
        assertEquals(Z.valueOf(markers), orbit.intervalAndAdvance());
        n = next;
      }
    }
  }
}
