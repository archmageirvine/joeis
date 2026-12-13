package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000045;
import junit.framework.TestCase;

/**
 * Tests Fibonacci decoding of masks wider than one machine word.
 * @author Gregory Morse
 */
public class A022290Test extends TestCase {

  public void testWideIndex() {
    final A022290 sequence = new A022290();
    final Sequence fib = new A000045().skip(2);
    for (int k = 0; k < 150; ++k) {
      final Z expected = fib.next();
      final Z mask = Z.ONE.shiftLeft(k);
      assertEquals(expected, sequence.a(mask));
      if (k != 0) {
        assertEquals(expected.add(1), A022290.zeckendorf(mask.setBit(0)));
      }
    }
  }
}
