package irvine.math.partition;

import irvine.math.z.Z;
import irvine.oeis.a330.A330996;
import irvine.oeis.a331.A331048;
import junit.framework.TestCase;

/**
 * Tests for published half-integer partition ratios.
 * @author Gregory Morse
 */
public class PartitionRatioRoundingTest extends TestCase {

  public void testHalfIntegerTies() {
    final A330996 ordinary = new A330996();
    assertEquals(Z.TWO, ordinary.skip(3).next()); // p(3)/q(3) = 3/2
    assertEquals(Z.TWO, ordinary.next()); // p(4)/q(4) = 5/2
    final A331048 multiplicative = new A331048();
    assertEquals(Z.TWO, multiplicative.skip(7).next()); // 3/2 for 8
    assertEquals(Z.TWO, multiplicative.skip(7).next()); // 5/2 for 16
  }
}
