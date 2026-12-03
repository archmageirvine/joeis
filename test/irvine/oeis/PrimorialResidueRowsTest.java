package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a360.A360407;
import irvine.oeis.a391.A391929;
import irvine.oeis.a391.A391930;
import irvine.oeis.a391.A391931;
import irvine.oeis.a391.A391932;
import irvine.oeis.a391.A391936;
import irvine.oeis.a391.A391937;
import junit.framework.TestCase;

/**
 * Check completeness and order of CRT rows and lifted fixed points.
 * @author Gregory Morse
 */
public class PrimorialResidueRowsTest extends TestCase {

  public void testInverseRowsAndFixedCounts() {
    final Sequence forward = new A391930();
    final Sequence inverse = new A360407();
    final Sequence fixed = new A391929();
    for (int n = 0; n <= 5; ++n) {
      final int size = Functions.PRIMORIAL_COUNT.i(n);
      final int[] undo = new int[size];
      for (int k = 0; k < size; ++k) {
        undo[k] = inverse.next().intValueExact();
      }
      long count = 0;
      for (int k = 0; k < size; ++k) {
        final int value = forward.next().intValueExact();
        assertEquals(k, undo[value]);
        if (value == k) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), fixed.next());
    }
  }

  public void testBlockPermutation() {
    final Sequence forward = new A391931();
    final Sequence inverse = new A391932();
    final int[] undo = new int[2559];
    for (int k = 1; k < undo.length; ++k) {
      undo[k] = inverse.next().intValueExact();
    }
    for (int k = 1; k < undo.length; ++k) {
      assertEquals(k, undo[forward.next().intValueExact()]);
    }
  }

  public void testEncodedFixedPointEnumeration() {
    final DirectSequence naive = new A391936();
    final Sequence fast = new A391937();
    for (long n = 0; n < 4096; ++n) {
      if (Functions.PRIMORIAL_BASE_EXP.z(n).equals(naive.a(n))) {
        assertEquals(Z.valueOf(n), fast.next());
      }
    }
    assertTrue(fast.next().compareTo(Z.valueOf(4096)) >= 0);
  }
}
