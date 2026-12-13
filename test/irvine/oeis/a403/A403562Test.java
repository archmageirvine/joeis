package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Check the factorization search against a direct scan for two bins.
 * @author Gregory Morse
 */
public class A403562Test extends TestCase {

  public void testTwoBins() {
    final Sequence seq = new A403562();
    assertEquals(2, seq.getOffset());
    int n = 0;
    while (true) {
      final Z[] d = Jaguar.factor(++n).divisorsSorted();
      int sum = 0;
      for (final Z weight : d) {
        sum += weight.intValueExact();
      }
      if (sum >= 2 * n && (sum & 1) == 0) {
        Z reach = Z.ONE;
        for (final Z weight : d) {
          reach = reach.or(reach.shiftLeft(weight.intValueExact()));
        }
        if (!reach.testBit(sum / 2)) {
          assertEquals(Z.valueOf(n), seq.next());
          return;
        }
      }
    }
  }
}
