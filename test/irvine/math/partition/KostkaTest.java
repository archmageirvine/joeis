package irvine.math.partition;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a005.A005651;
import irvine.oeis.a104.A104778;
import irvine.oeis.a104.A104779;
import junit.framework.TestCase;

/**
 * Test the distributions and column sums of Kostka matrices.
 * @author Gregory Morse
 */
public class KostkaTest extends TestCase {

  public void testTotals() {
    final A104778 columns = new A104778();
    final A104779 total = new A104779();
    final A005651 words = new A005651();
    for (int n = 0; n <= 7; ++n) {
      final IntegerPartition ip = new IntegerPartition(n);
      Z sum = Z.ZERO;
      while (ip.next() != null) {
        sum = sum.add(columns.next());
      }
      assertEquals(total.next(), sum);
      final List<Z> dist = Kostka.distribution(n);
      assertEquals(words.next(), dist.stream().reduce(Z.ZERO, Z::add));
    }
  }
}
