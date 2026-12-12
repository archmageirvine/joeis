package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a065.A065621;
import irvine.oeis.a379.A379113;
import irvine.oeis.a379.A379129;
import junit.framework.TestCase;

/**
 * Compare the divisor scans with direct definitions at small indices.
 * @author Gregory Morse
 */
public class CarrylessDivisorTest extends TestCase {

  public void testDivisorMatches() {
    final A065621 p = new A065621();
    for (int n = 1; n <= 200; ++n) {
      int count = 0;
      long largest = 1;
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          final boolean expected = Z.valueOf(n).equals(BinaryPolynomial.multiply(p.a(d), Z.valueOf(n / d)));
          assertEquals(expected, A325565.matches(Z.valueOf(n), Z.valueOf(d)));
          if (expected) {
            ++count;
            if (d < n) {
              largest = d;
            }
          }
        }
      }
      assertEquals(count, A325565.count(Z.valueOf(n)));
      assertEquals(Z.valueOf(largest), A325567.largestProper(Z.valueOf(n)));
    }
  }

  public void testUnitaryDivisors() {
    final A065621 p = new A065621();
    final A379113 greatest = new A379113();
    final A379129 counts = new A379129();
    for (int n = 1; n <= 200; ++n) {
      int count = 0;
      long largest = 1;
      for (int d = 2; d < n; ++d) {
        if (n % d == 0 && Functions.GCD.l(d, n / d) == 1
            && Functions.SIGMA1.z(n).equals(BinaryPolynomial.multiply(p.a(Functions.SIGMA1.z(d)), Functions.SIGMA1.z(n / d)))) {
          ++count;
          largest = d;
        }
      }
      assertEquals(Z.valueOf(count), counts.next());
      assertEquals(Z.valueOf(largest), greatest.next());
    }
  }
}
