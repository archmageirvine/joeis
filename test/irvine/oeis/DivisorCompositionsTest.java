package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a309.A309837;
import irvine.oeis.a327.A327642;
import junit.framework.TestCase;

/**
 * Check composition and partition-record counts against direct enumeration.
 * @author Gregory Morse
 */
public class DivisorCompositionsTest extends TestCase {

  private static long literal(final int total, final int remaining, final int used, final boolean distinct) {
    if (remaining == 0) {
      return 1;
    }
    long count = 0;
    for (int d = 1; d <= remaining; d += 2) {
      if (total % d == 0 && (!distinct || (used & (1 << d)) == 0)) {
        count += literal(total, remaining - d, used | (1 << d), distinct);
      }
    }
    return count;
  }

  public void testCompositions() {
    for (final boolean distinct : new boolean[] {false, true}) {
      final DivisorCompositions seq = new DivisorCompositions((n, d) -> (d & 1) != 0, distinct);
      for (int n = 0; n <= 24; ++n) {
        assertEquals(Z.valueOf(literal(n, n, 0, distinct)), seq.next());
      }
    }
  }

  public void testPartitionRecords() {
    final A327642 source = new A327642();
    final A309837 records = new A309837();
    Z maximum = Z.ZERO;
    for (int n = 0; n <= 400; ++n) {
      final Z count = source.next();
      if (count.compareTo(maximum) > 0) {
        assertEquals(Z.valueOf(n), records.next());
        maximum = count;
      }
    }
    assertTrue(records.next().compareTo(Z.valueOf(400)) > 0);
  }
}
