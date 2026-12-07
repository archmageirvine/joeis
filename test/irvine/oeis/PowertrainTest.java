package irvine.oeis;

import java.math.BigInteger;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a133.A133500;
import irvine.oeis.a309.A309385;
import junit.framework.TestCase;

/**
 * Tests the decimal powertrain map.
 * @author Gregory Morse
 */
public class PowertrainTest extends TestCase {

  private static BigInteger literal(final BigInteger n) {
    final String digits = n.toString();
    BigInteger result = BigInteger.ONE;
    for (int k = 0; k < digits.length(); k += 2) {
      final int exponent = k + 1 < digits.length() ? Character.digit(digits.charAt(k + 1), 10) : 1;
      result = result.multiply(BigInteger.valueOf(Character.digit(digits.charAt(k), 10)).pow(exponent));
    }
    return result;
  }

  public void testPairsAndUnpairedDigits() {
    final A133500 seq = new A133500();
    for (int n = 0; n < 10000; ++n) {
      assertEquals(literal(BigInteger.valueOf(n)).toString(), seq.next().toString());
    }
  }

  public void testOrbit() {
    final List<Z> values = A133500.orbit(Z.valueOf(128));
    assertEquals(List.of(Z.valueOf(128), Z.EIGHT), values);
    assertEquals(Z.EIGHT, A133500.fixedPoint(Z.valueOf(128)));
    assertEquals(1, A133500.steps(Z.valueOf(128)));
    assertEquals(Z.ONE, A133500.powertrain(Z.valueOf(1000)));
    assertEquals(Z.valueOf(52), A133500.highPoint(52));
  }

  public void testLargeBasin() {
    final A309385 seq = new A309385();
    BigInteger previous = BigInteger.ZERO;
    for (int k = 0; k < 32; ++k) {
      BigInteger n = new BigInteger(seq.next().toString());
      assertTrue(previous.compareTo(n) < 0);
      previous = n;
      BigInteger image = literal(n);
      for (int i = 0; i < 32 && !n.equals(image); ++i) {
        n = image;
        image = literal(n);
      }
      assertEquals(n, image);
      assertEquals(new BigInteger("24547284284866560000000000"), n);
    }
  }
}
