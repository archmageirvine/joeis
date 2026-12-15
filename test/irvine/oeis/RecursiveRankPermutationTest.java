package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a255.A255565;
import irvine.oeis.a255.A255566;
import irvine.oeis.a256.A256450;
import irvine.oeis.a260.A260430;
import irvine.oeis.a269.A269391;
import irvine.oeis.a269.A269392;
import irvine.oeis.a273.A273670;
import irvine.oeis.a275.A275845;
import irvine.oeis.a275.A275846;
import irvine.oeis.a275.A275847;
import irvine.oeis.a275.A275848;
import irvine.oeis.a276.A276957;
import irvine.oeis.a276.A276958;
import junit.framework.TestCase;

/**
 * Test the complementary ranks and inverse permutations.
 * @author Gregory Morse
 */
public class RecursiveRankPermutationTest extends TestCase {

  private void check(final RecursiveRankPermutation f, final RecursiveRankPermutation g, final int limit) {
    for (int k = f.getOffset(); k < limit; ++k) {
      assertEquals(Z.valueOf(k), f.a(g.a(k)));
    }
  }

  public void testInverse() {
    check(new A255565(), new A255566(), 64);
    check(new A260430(), new A260430(), 500);
    check(new A269391(), new A269392(), 500);
    check(new A275845(), new A275846(), 500);
    check(new A275847(), new A275848(), 500);
    check(new A276957(), new A276958(), 500);
  }

  public void testFactorial() {
    final Sequence max = new A273670();
    final Sequence ones = new A256450();
    for (int k = 0; k < 500; ++k) {
      final Z n = Z.valueOf(k);
      assertEquals(max.next(), RecursiveRankPermutation.complement(RecursiveRankPermutation.SHIFT).apply(n));
      assertEquals(ones.next(), RecursiveRankPermutation.complement(RecursiveRankPermutation.NO_ONES).apply(n));
    }
  }
}
