package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a319.A319468;
import junit.framework.TestCase;

/**
 * Tests for partitions into decimal palindromes.
 * @author Gregory Morse
 */
public class PalindromePartitionsTest extends TestCase {

  private long brute(final int total, final int parts, final int min, final boolean distinct) {
    if (parts == 0) {
      return total == 0 ? 1 : 0;
    }
    long count = 0;
    for (int p = min; p * parts <= total; ++p) {
      final String decimal = Integer.toString(p);
      if (new StringBuilder(decimal).reverse().toString().equals(decimal)) {
        count += brute(total - p, parts - 1, distinct ? p + 1 : p, distinct);
      }
    }
    return count;
  }

  private void check(final Sequence seq, final int parts, final boolean distinct) {
    for (int n = seq.getOffset(); n <= 80; ++n) {
      assertEquals(Z.valueOf(brute(n, parts, 1, distinct)), seq.next());
    }
  }

  public void testRepeated() {
    check(new A319468(), 2, false);
  }

  public void testDistinct() {
    check(new A341155(), 2, true);
    check(new A341156(), 3, true);
    check(new A341159(), 6, true);
  }
}
