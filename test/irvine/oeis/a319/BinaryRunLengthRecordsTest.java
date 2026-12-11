package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.a175.A175046;
import junit.framework.TestCase;

/**
 * Check the direct record generator against a scan of the run-length map.
 * @author Gregory Morse
 */
public class BinaryRunLengthRecordsTest extends TestCase {

  public void testRecords() {
    final A175046 seq = new A175046();
    final A319422 values = new A319422();
    final A319423 indices = new A319423();
    Z maximum = Z.ZERO;
    for (int k = 1; k < (1 << 14); ++k) {
      final Z t = seq.next();
      if (t.compareTo(maximum) > 0) {
        assertEquals(t, values.next());
        assertEquals(Z.valueOf(k), indices.next());
        maximum = t;
      }
    }
  }
}
