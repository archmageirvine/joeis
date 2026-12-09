package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a129.A129602;
import irvine.oeis.a160.A160531;
import irvine.oeis.a164.A164707;
import irvine.oeis.a164.A164708;
import irvine.oeis.a166.A166110;
import irvine.oeis.a166.A166111;
import irvine.oeis.a175.A175047;
import junit.framework.TestCase;

/**
 * Tests distinguishing binary-run conventions.
 * @author Gregory Morse
 */
public class BinaryRunFamiliesTest extends TestCase {

  private static void check(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testTransform() {
    check(new A129602(), 0, 3, 6, 15, 24, 13);
    check(new A175047(), 1, 4, 3, 8, 9, 12);
  }

  public void testComplement() {
    final A164707 uniform = new A164707();
    final A164708 nonuniform = new A164708();
    Z a = uniform.next();
    Z b = nonuniform.next();
    for (int n = 1; n <= 256; ++n) {
      final Z value = Z.valueOf(n);
      assertTrue(a.equals(value) ^ b.equals(value));
      if (a.equals(value)) {
        a = uniform.next();
      } else {
        b = nonuniform.next();
      }
    }
  }

  public void testTies() {
    check(new A166110(), 2, 4, 5, 8, 9, 10);
    check(new A166111(), 1, 2, 3, 5, 6, 7);
  }

  public void testMixedParity() {
    check(new A160531(), 4, 6, 9, 11, 13, 16);
  }
}
