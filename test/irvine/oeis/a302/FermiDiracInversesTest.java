package irvine.oeis.a302;

import irvine.factor.factor.FermiDirac;
import irvine.math.z.Z;
import irvine.oeis.a050.A050376;
import irvine.oeis.a052.A052330;
import irvine.oeis.a163.A163355;
import irvine.oeis.a163.A163356;
import irvine.oeis.a255.A255129;
import irvine.oeis.a255.A255130;
import junit.framework.TestCase;

/**
 * Tests for inverse permutations.
 * @author Gregory Morse
 */
public class FermiDiracInversesTest extends TestCase {

  public void testHilbertInverse() {
    final A163356 forward = new A163356();
    final A163355 inverse = new A163355();
    for (int k = 0; k < 4096; ++k) {
      assertEquals(Z.valueOf(k), inverse.a(forward.next()));
    }
  }

  public void testFermiDiracEncoding() {
    final A052330 forward = new A052330();
    for (int k = 0; k < 512; ++k) {
      assertEquals(Z.valueOf(k), FermiDirac.encode(forward.next()));
    }
    final A050376 factors = new A050376();
    for (int k = 0; k < 256; ++k) {
      assertEquals(Z.ONE.shiftLeft(k), FermiDirac.encode(factors.next()));
    }
  }

  public void testHilbertFermiDiracInverse() {
    final A302781 forward = new A302781();
    final A302782 inverse = new A302782();
    final Z[] index = new Z[64];
    for (int n = 1; n <= index.length; ++n) {
      index[n - 1] = inverse.next();
    }
    for (int k = 0; k < 128; ++k) {
      final Z n = forward.next();
      if (n.compareTo(Z.valueOf(index.length)) <= 0) {
        assertEquals(Z.valueOf(k), index[n.intValueExact() - 1]);
      }
    }
  }

  public void testLudicFixedPoint() {
    final A255129 forward = new A255129();
    final A255130 inverse = new A255130();
    assertEquals(Z.ONE, inverse.next());
    final Z[] index = new Z[63];
    for (int n = 2; n <= index.length + 1; ++n) {
      index[n - 2] = inverse.next();
    }
    for (int k = 2; k <= 64; ++k) {
      final Z n = forward.next();
      if (n.compareTo(Z.valueOf(index.length + 1)) <= 0) {
        assertEquals(Z.valueOf(k), index[n.intValueExact() - 2]);
      }
    }
  }
}
