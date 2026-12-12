package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import junit.framework.TestCase;

/**
 * Tests for aligned term-by-term arithmetic.
 * @author Gregory Morse
 */
public class IndexedArithmeticTest extends TestCase {

  public void testShiftedOperands() {
    final Sequence difference = new Combiner(3, new A000027().skip(2), new A000027().skip(3), Combiner.SUBTRACT);
    final Sequence gcd = new Combiner(3, new A000027().skip(2), new A000027().skip(6), Combiner.GCD);
    final Sequence lcm = new Combiner(3, new A000027().skip(2), new A000027().skip(6), Functions.LCM::z);
    assertEquals(3, difference.getOffset());
    for (long n = 3; n < 100; ++n) {
      final long d = (n & 3) == 0 ? 4 : (n & 1) == 0 ? 2 : 1;
      assertEquals(Z.NEG_ONE, difference.next());
      assertEquals(Z.valueOf(d), gcd.next());
      assertEquals(Z.valueOf(n * (n + 4) / d), lcm.next());
    }
  }
}
