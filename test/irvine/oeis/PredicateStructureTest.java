package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a096.A096848;
import irvine.oeis.a370.A370688;
import junit.framework.TestCase;

/**
 * Verify the arithmetic shortcuts against their original predicates.
 * @author Gregory Morse
 */
public class PredicateStructureTest extends TestCase {

  public void testTrialDivision() {
    for (int n = -7; n < 1000; ++n) {
      final Z value = Z.valueOf(n);
      assertEquals(n >= 2 && value.isPrime(), ExactPrimePredicate.byTrialDivision(value));
    }
  }

  public void testDivisorDifference() {
    final Sequence seq = new A096848();
    for (int n = 1; n <= 2000; ++n) {
      long sum = 0;
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          sum += n - d;
        }
      }
      final Z value = Z.valueOf(sum);
      if (value.isPrime()) {
        assertEquals(value, seq.next());
      }
    }
  }

  private boolean matches(final int n) {
    if (n <= 1) {
      return true;
    }
    final int root = 1 + (n - 1) % 9;
    for (int b = 2; b <= root; ++b) {
      int m = n;
      while (m % b == 0) {
        m /= b;
      }
      if (m == 1) {
        return b == root;
      }
    }
    return false;
  }

  public void testPowerBase() {
    final Sequence seq = new A370688();
    for (int n = 0; n <= 100000; ++n) {
      if (matches(n)) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }
}
