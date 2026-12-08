package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a001.A001822;
import irvine.oeis.a113.A113504;
import irvine.oeis.a115.A115212;
import irvine.oeis.a115.A115213;
import irvine.oeis.a395.A395812;
import irvine.oeis.a402.A402487;
import irvine.oeis.a402.A402786;
import irvine.oeis.a402.A402787;

import junit.framework.TestCase;

/**
 * Check the specialized record searches against direct enumeration.
 * @author Gregory Morse
 */
public class RecordAdapterFamiliesTest extends TestCase {

  public void testBinaryTreeRecords() {
    final Sequence root = new A402487();
    final Sequence positions = new A402787();
    final Sequence values = new A402786();
    Z maximum = Z.ZERO;
    for (int k = 2; k <= 8192; ++k) {
      final Z value = root.next();
      if (value.compareTo(maximum) > 0) {
        assertEquals(Z.valueOf(k), positions.next());
        assertEquals(value, values.next());
        maximum = value;
      }
    }
  }

  public void testBinaryDigitHistograms() {
    final Sequence root = new A113504();
    final Sequence positions = new A115213();
    final Sequence values = new A115212();
    Z maximum = Z.NEG_ONE;
    for (int k = 0; k <= 300; ++k) {
      final Z value = root.next();
      if (value.compareTo(maximum) > 0) {
        assertEquals(Z.valueOf(k), positions.next());
        assertEquals(value, values.next());
        maximum = value;
      }
    }
  }

  public void testResidueClassDivisorProfiles() {
    final Sequence root = new A001822();
    final Sequence positions = new A395812();
    Z maximum = Z.NEG_ONE;
    for (int k = 1; k <= 2000; ++k) {
      final Z value = root.next();
      if (value.compareTo(maximum) > 0) {
        assertEquals(Z.valueOf(k), positions.next());
        maximum = value;
      }
    }
  }
}
