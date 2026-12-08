package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a093.A093510;
import irvine.oeis.a093.A093514;
import irvine.oeis.a245.A245191;
import irvine.oeis.ca.BinaryIntegerAutomaton;
import junit.framework.TestCase;

/**
 * Tests for one-dimensional binary automata.
 * @author Gregory Morse
 */
public class BinaryIntegerAutomatonTest extends TestCase {

  public void testIntegerRules() {
    for (int n = 0; n <= 512; ++n) {
      final Z value = Z.valueOf(n);
      final Z rule = value.multiply2();
      final String digits = Integer.toBinaryString(n);
      for (int width = 2; width <= 3; ++width) {
        final String padded = (width == 2 ? "0" : "00") + digits;
        int expected = 0;
        for (int j = 0; j < digits.length(); ++j) {
          expected = 2 * expected + ((2 * n >>> Integer.parseInt(padded.substring(j, j + width), 2)) & 1);
        }
        assertEquals(Z.valueOf(expected), BinaryIntegerAutomaton.local(value, width, rule));
      }
      int expected = 0;
      int weight = 0;
      for (int j = 0; j < digits.length(); ++j) {
        weight += digits.charAt(j) - '0';
        expected = 2 * expected + ((2 * n >>> weight) & 1);
      }
      assertEquals(Z.valueOf(expected), BinaryIntegerAutomaton.suffixPopulation(value, rule));
    }
  }

  public void testHalfLine() {
    final Sequence seq = new A245191();
    for (int n = 0; n <= 50; ++n) {
      Z expected = Z.ZERO;
      for (int k = 0; 2 * k <= n; ++k) {
        // Reflect paths at the first visit to -1. In parity the subtraction is addition.
        if (Binomial.binomial(n + 1, k).isOdd()) {
          expected = expected.setBit(n - 2 * k);
        }
      }
      assertEquals(expected, seq.next());
    }
  }

  public void testPrimeTransforms() {
    final boolean[] composite = new boolean[1024];
    composite[0] = true;
    composite[1] = true;
    for (int k = 2; k * k < composite.length; ++k) {
      if (!composite[k]) {
        for (int j = k * k; j < composite.length; j += k) {
          composite[j] = true;
        }
      }
    }
    final Sequence rule30 = new A093510();
    final Sequence rule90 = new A093514();
    for (int n = 1; n < composite.length; ++n) {
      final boolean left = n >= 2 && !composite[n - 2];
      final boolean middle = !composite[n - 1];
      final boolean right = !composite[n];
      if (left ^ (middle || right)) {
        assertEquals(Z.valueOf(n), rule30.next());
      }
      if (left ^ right) {
        assertEquals(Z.valueOf(n), rule90.next());
      }
    }
  }
}
