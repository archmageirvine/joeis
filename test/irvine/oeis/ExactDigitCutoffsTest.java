package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a060.A060130;
import irvine.oeis.a136.A136610;
import irvine.oeis.a196.A196564;
import junit.framework.TestCase;

/**
 * Tests direct and sequential digit operations beyond the old encodings.
 * @author Gregory Morse
 */
public class ExactDigitCutoffsTest extends TestCase {

  public void testFactoradicDigits() {
    final A060130 seq = new A060130();
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ONE, seq.a(6));
    final Z tenFactorial = Functions.FACTORIAL.z(10);
    assertEquals(Z.ONE, seq.a(tenFactorial.multiply(10)));
    assertEquals(Z.TWO, seq.a(tenFactorial.multiply(10).add(1)));
    assertEquals(Z.TWO, seq.a(Functions.FACTORIAL.z(35).multiply(35).add(1)));
    assertEquals(Z.ONE, seq.next());
  }

  public void testUnboundedOddDigits() {
    final A196564 digits = new A196564();
    final A136610 fib = new A136610();
    assertEquals(Z.ZERO, digits.next());
    final Z n = Z.TEN.pow(80).multiply(3).add(7);
    assertEquals(Z.TWO, digits.a(n));
    for (int k = 0; k < 150; ++k) {
      final String decimal = Functions.FIBONACCI.z(k).toString();
      final long want = decimal.chars().filter(c -> (c & 1) != 0).count();
      assertEquals(Z.valueOf(want), fib.next());
    }
    assertEquals(Z.ONE, digits.next());
  }
}
