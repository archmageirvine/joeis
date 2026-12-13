package irvine.math.z;

import irvine.oeis.a003.A003714;
import irvine.oeis.a003.A003754;
import junit.framework.TestCase;

/**
 * Checks Fibonacci masks against independent ordered binary-word enumerators.
 * @author Gregory Morse
 */
public class ZeckendorfTest extends TestCase {

  public void testOrdinary() {
    final A003714 words = new A003714();
    for (int n = 0; n < 4096; ++n) {
      final Z input = Z.valueOf(n);
      final Z mask = Zeckendorf.encode(input);
      assertEquals(words.next(), mask);
      assertEquals(input, Zeckendorf.decode(mask));
    }
  }

  public void testDual() {
    final A003754 words = new A003754();
    for (int n = 0; n < 4096; ++n) {
      final Z input = Z.valueOf(n);
      final Z mask = Zeckendorf.dual(input);
      assertEquals(words.next(), mask);
      assertEquals(input, Zeckendorf.decode(mask));
    }
  }

  public void testWideMasks() {
    final Z ordinary = Z.ONE.shiftLeft(160).setBit(130).setBit(79).setBit(0);
    final Z dual = Z.ONE.shiftLeft(170).subtract(1).clearBit(160).clearBit(64);
    assertEquals(ordinary, Zeckendorf.encode(Zeckendorf.decode(ordinary)));
    assertEquals(dual, Zeckendorf.dual(Zeckendorf.decode(dual)));
  }
}
