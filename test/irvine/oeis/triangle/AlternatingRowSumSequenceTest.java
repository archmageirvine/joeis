package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a090.A090212;
import irvine.oeis.a107.A107269;
import irvine.oeis.a321.A321200;
import junit.framework.TestCase;

/**
 * Tests for signed row sums and related table sections.
 * @author Gregory Morse
 */
public class AlternatingRowSumSequenceTest extends TestCase {

  public void testIrregularRows() {
    final Sequence seq = new AlternatingRowSumSequence(1, new A000027(), n -> (n & 1) == 0 ? 2 : 3);
    assertEquals(1, seq.getOffset());
    assertEquals(Z.TWO, seq.next());
    assertEquals(Z.NEG_ONE, seq.next());
    assertEquals(Z.SEVEN, seq.next());
  }

  public void testOddFirstColumn() {
    final Sequence seq = new A090212();
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.valueOf(-4), seq.next());
    assertEquals(Z.valueOf(73), seq.next());
  }

  public void testMotzkinSection() {
    final Sequence seq = new A107269();
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.THREE, seq.next());
  }

  public void testSignedRiordanRows() {
    final Sequence seq = new A321200();
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.NEG_ONE, seq.next());
    assertEquals(Z.TWO, seq.next());
    assertEquals(Z.valueOf(-4), seq.next());
  }
}
