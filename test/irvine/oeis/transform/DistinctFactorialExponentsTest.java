package irvine.oeis.transform;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import junit.framework.TestCase;

/**
 * Test conversion of factorial-scaled Euler exponents.
 * @author Gregory Morse
 */
public class DistinctFactorialExponentsTest extends TestCase {

  public void testBinary() {
    // 1/(1-x) is the product of 1+x^k over powers of two.
    final Sequence seq = new DistinctFactorialExponents(new Sequence1() {
      private int mN = 0;

      @Override
      public Z next() {
        return ++mN == 1 ? Z.ONE : Z.ZERO;
      }
    });
    for (int n = 1; n <= 64; ++n) {
      assertEquals(Integer.bitCount(n) == 1 ? Functions.FACTORIAL.z(n) : Z.ZERO, seq.next());
    }
  }
}
