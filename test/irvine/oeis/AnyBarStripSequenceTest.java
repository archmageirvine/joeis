package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a254.A254458;
import junit.framework.TestCase;

public class AnyBarStripSequenceTest extends TestCase {

  public void testWidthSix() {
    final Sequence profile = new AnyBarStripSequence(6);
    final Sequence rational = new A254458();
    for (int k = 0; k < 30; ++k) {
      assertEquals(rational.next(), profile.next());
    }
  }

  public void testWidthOne() {
    final Sequence profile = new AnyBarStripSequence(1);
    assertEquals(Z.ONE, profile.next());
    for (int k = 0; k < 20; ++k) {
      assertEquals(Z.ONE.shiftLeft(k), profile.next());
    }
  }
}
