package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a025.A025487;
import junit.framework.TestCase;

/**
 * Tests for ranking the products of primorials.
 * @author Gregory Morse
 */
public class PrimorialProductRankTest extends TestCase {

  public void testPositions() {
    final Sequence values = new A025487();
    final PrimorialProductRank rank = new PrimorialProductRank();
    for (int n = 1; n <= 200; ++n) {
      final Z value = values.next();
      assertEquals(Z.valueOf(n), rank.rank(value));
      assertEquals(Z.valueOf(n - 1), rank.rank(value.subtract(1)));
    }
  }
}
