package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a161.A161328;
import irvine.oeis.a161.A161330;
import irvine.oeis.a161.A161336;
import irvine.oeis.a220.A220478;
import irvine.oeis.a294.A294960;
import junit.framework.TestCase;

/**
 * Tests for tridents and the parallel-contact rule.
 * @author Gregory Morse
 */
public class SnowflakeToothpickTest extends TestCase {

  private static void prefix(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testSeeds() {
    prefix(new A161328(), 0, 1, 4, 9, 16, 29, 40, 57, 72);
    prefix(new A161330(), 0, 2, 8, 14, 20, 38, 44, 62, 80);
    prefix(new A294960(), 0, 2, 8, 14, 20, 26, 44, 50, 68);
  }

  public void testWedge() {
    final Sequence full = new A161330().skip(1);
    final Sequence tree = new A161336();
    final Sequence wedge = new A220478();
    for (int n = 0; n < 128; ++n) {
      final Z t = tree.next();
      assertEquals(t.multiply(6).add(2), full.next());
      assertEquals(t.add(n), wedge.next());
    }
  }
}
