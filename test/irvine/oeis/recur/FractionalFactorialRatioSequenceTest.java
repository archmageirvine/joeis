package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.a276.A276100;
import irvine.oeis.a276.A276101;
import irvine.oeis.a276.A276102;
import irvine.oeis.a364.A364179;
import irvine.oeis.a365.A365025;
import junit.framework.TestCase;

/**
 * Tests for exact ratios of factorials at fractional indices.
 * @author Gregory Morse
 */
public class FractionalFactorialRatioSequenceTest extends TestCase {

  public void testSameIntegralIndex() {
    final Z target = Z.valueOf(77636318760L);
    assertEquals(target, new A276100().a(2));
    assertEquals(target, new A276101().a(3));
    assertEquals(target, new A276102().a(5));
  }

  public void testHalfIndex() {
    final A364179 seq = new A364179();
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.valueOf(840), seq.next());
    assertEquals(Z.valueOf(2771340), seq.next());
  }

  public void testArray() {
    final A365025 seq = new A365025();
    assertEquals(Z.ONE, seq.matrixElement(0, 3));
    assertEquals(Z.ONE, seq.matrixElement(3, 0));
    assertEquals(Z.TEN, seq.matrixElement(1, 1));
  }
}
