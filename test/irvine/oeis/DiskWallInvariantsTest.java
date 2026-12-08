package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a061.A061605;
import junit.framework.TestCase;

/**
 * Tests for phase-I disk invariants.
 * @author Gregory Morse
 */
public class DiskWallInvariantsTest extends TestCase {

  public void testWindingOne() {
    final Sequence polynomial = new A061605();
    for (int n = 0; n < 15; ++n) {
      assertEquals(polynomial.next(), DiskWallInvariants.phaseI(n, 3, 1));
    }
  }

  public void testFirstRows() {
    for (int winding = 1; winding <= 8; ++winding) {
      for (int n = 0; n < 7; ++n) {
        assertEquals(n == 0 && winding == 1 ? Z.ONE : Z.ZERO, DiskWallInvariants.phaseI(n, 0, winding));
        assertEquals(Z.valueOf(n + 1), DiskWallInvariants.phaseI(n, 1, winding));
      }
    }
  }

  public void testCovers() {
    assertEquals(Z.valueOf(62), DiskWallInvariants.phaseI(2, 2, 2));
    assertEquals(Z.valueOf(14496), DiskWallInvariants.phaseI(2, 4, 4));
  }

  public void testProjectivePlane() {
    assertEquals(Z.ONE, DiskWallInvariants.projectivePlane(0, 1));
    assertEquals(Z.ZERO, DiskWallInvariants.projectivePlane(0, 2));
    assertEquals(Z.valueOf(4), DiskWallInvariants.projectivePlane(3, -2));
    assertEquals(Z.valueOf(-344), DiskWallInvariants.projectivePlane(6, -4));
    assertEquals(Z.valueOf(648), DiskWallInvariants.projectivePlane(4, 2));
  }

  public void testPhaseIII() {
    assertEquals(Z.TWO, DiskWallInvariants.phaseIII(0, 0, 1));
    assertEquals(Z.ZERO, DiskWallInvariants.phaseIII(2, 2, 3));
    assertEquals(Z.valueOf(5012), DiskWallInvariants.phaseIII(5, 2, 3));
    for (int w = 1; w <= 5; ++w) {
      for (int t = w; t <= w + 4; ++t) {
        for (int s = 0; s <= 4; ++s) {
          assertEquals(DiskWallInvariants.phaseIII(t, s, w), DiskWallInvariants.phaseIII(s + w, t - w, w));
        }
      }
    }
  }
}
