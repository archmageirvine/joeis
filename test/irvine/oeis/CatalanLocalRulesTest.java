package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.set.IntegerPermutation;
import irvine.math.z.Z;
import irvine.oeis.a122.A122363;
import irvine.oeis.a122.A122364;
import irvine.oeis.a123.A123492;
import irvine.oeis.a123.A123493;
import irvine.oeis.a123.A123494;
import irvine.oeis.a123.A123495;
import irvine.oeis.a123.A123496;
import irvine.oeis.a123.A123497;
import irvine.oeis.a123.A123498;
import irvine.oeis.a123.A123499;
import irvine.oeis.a123.A123500;
import irvine.oeis.a123.A123501;
import irvine.oeis.a123.A123502;
import irvine.oeis.a123.A123503;
import irvine.oeis.a123.A123715;
import irvine.oeis.a123.A123716;
import irvine.oeis.a123.A123717;
import irvine.oeis.a123.A123718;
import irvine.oeis.a130.A130339;
import irvine.oeis.a130.A130340;
import irvine.oeis.a130.A130369;
import irvine.oeis.a130.A130370;
import irvine.oeis.a130.A130371;
import irvine.oeis.a130.A130372;
import irvine.oeis.a130.A130373;
import irvine.oeis.a130.A130374;
import irvine.oeis.a130.A130375;
import irvine.oeis.a130.A130376;
import junit.framework.TestCase;

/**
 * Check the published Catalan inverse pairs on complete size classes.
 * @author Gregory Morse
 */
public class CatalanLocalRulesTest extends TestCase {

  private static void assertInverse(final Sequence forward, final Sequence backward) {
    // All trees up to and including size seven.
    final int[] f = new int[626];
    final int[] g = new int[f.length];
    for (int k = 0; k < f.length; ++k) {
      f[k] = forward.next().intValueExact();
      g[k] = backward.next().intValueExact();
    }
    for (int k = 0; k < f.length; ++k) {
      assertEquals(k, g[f[k]]);
      assertEquals(k, f[g[k]]);
    }
  }

  public void testPairs() {
    assertInverse(new A122363(), new A122364());
    assertInverse(new A123493(), new A123494());
    assertInverse(new A123495(), new A123496());
    assertInverse(new A123497(), new A123498());
    assertInverse(new A123499(), new A123500());
    assertInverse(new A123501(), new A123502());
    assertInverse(new A123715(), new A123716());
    assertInverse(new A123717(), new A123718());
    assertInverse(new A130369(), new A130370());
    assertInverse(new A130371(), new A130372());
    assertInverse(new A130375(), new A130376());
  }

  public void testInvolutions() {
    assertInverse(new A123492(), new A123492());
    assertInverse(new A123503(), new A123503());
    assertInverse(new A130339(), new A130339());
    assertInverse(new A130340(), new A130340());
    assertInverse(new A130373(), new A130373());
    assertInverse(new A130374(), new A130374());
  }

  public void testBlockCyclesOfIdentity() {
    final Sequence cycles = new CatalanBlockCycleSequence(s -> s, p -> Z.valueOf(IntegerPermutation.countCycles(p, 1)));
    for (int n = 0; n <= 9; ++n) {
      assertEquals(Functions.CATALAN.z(n), cycles.next());
    }
  }
}
