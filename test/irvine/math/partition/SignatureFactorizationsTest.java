package irvine.math.partition;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimeSignatureFilterSequence;
import irvine.oeis.a001.A001055;
import irvine.oeis.a045.A045778;
import junit.framework.TestCase;

/**
 * Tests for count recurrences and the prime assignment frontier.
 * @author Gregory Morse
 */
public class SignatureFactorizationsTest extends TestCase {

  public void testCounts() {
    final A001055 all = new A001055();
    final A045778 distinct = new A045778();
    final SignatureFactorizations first = new SignatureFactorizations(false);
    final SignatureFactorizations second = new SignatureFactorizations(true);
    for (int n = 1; n <= 200; ++n) {
      final FactorSequence fs = Jaguar.factor(n);
      final int[] e = Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray();
      assertEquals(all.next(), first.count(e));
      assertEquals(distinct.next(), second.count(e));
    }
  }

  public void testAssignmentFrontier() {
    final PrimeSignatureFilterSequence squares = new PrimeSignatureFilterSequence(e -> e.length == 1 && e[0] == 2);
    for (int i = 1; i <= 50; ++i) {
      assertEquals(Functions.PRIME.z(i).square(), squares.next());
    }
    final PrimeSignatureFilterSequence products = new PrimeSignatureFilterSequence(e -> e.length == 2 && e[0] + e[1] == 3);
    Z term = products.next();
    for (int i = 1; i <= 2000; ++i) {
      final FactorSequence fs = Jaguar.factor(i);
      if (fs.omega() == 2 && fs.bigOmega() == 3) {
        assertEquals(Z.valueOf(i), term);
        term = products.next();
      }
    }
    assertTrue(term.compareTo(Z.valueOf(2000)) > 0);
  }
}
