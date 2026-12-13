package irvine.oeis.a353;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check structural record search against a scan of all candidate integers.
 * @author Gregory Morse
 */
public class DistinctExponentRecordsTest extends TestCase {

  public void testRecords() {
    final A353695 seq = new A353695();
    Z record = Z.ZERO;
    for (long n = 1; n <= 20000; ++n) {
      final Z value = A353693.multiplier(Z.valueOf(n));
      if (value.compareTo(record) > 0) {
        assertEquals(Z.valueOf(n), seq.next());
        record = value;
      }
    }
    assertTrue(seq.next().compareTo(20000) > 0);
  }
}
