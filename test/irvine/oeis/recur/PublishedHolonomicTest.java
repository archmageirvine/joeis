package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a129.A129779;
import irvine.oeis.a329.A329304;
import irvine.oeis.a329.A329305;
import junit.framework.TestCase;

/**
 * Tests for published polynomial recurrences and their initial indices.
 * @author Gregory Morse
 */
public class PublishedHolonomicTest extends TestCase {

  public void testSecondOrderRecurrence() {
    final Sequence num = new A329304();
    final Sequence den = new A329305();
    assertEquals(Z.ZERO, num.next());
    assertEquals(Z.ONE, den.next());
    assertEquals(Z.ONE, num.next());
    assertEquals(Z.ONE, den.next());
    assertEquals(Z.EIGHT, num.next());
    assertEquals(Z.NINE, den.next());
    assertEquals(Z.valueOf(217), num.next());
    assertEquals(Z.valueOf(244), den.next());
  }

  public void testDelayedStart() {
    final Sequence seq = new A129779();
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.NEG_ONE, seq.next());
    assertEquals(Z.TWO, seq.next());
    assertEquals(Z.SIX.negate(), seq.next());
    assertEquals(Z.valueOf(30), seq.next());
  }
}
