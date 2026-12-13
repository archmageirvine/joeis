package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a122.A122242;
import irvine.oeis.a122.A122245;
import irvine.oeis.a376.A376402;
import irvine.oeis.a376.A376415;
import junit.framework.TestCase;

/**
 * Tests Catalan column extraction against flattened rows and XOR against words.
 * @author Gregory Morse
 */
public class CatalanColumnsTest extends TestCase {

  private static void checkColumn(final Sequence col, final Sequence flat, final int start) {
    flat.skip(start - 1);
    for (int n = 1; n <= 100; ++n) {
      assertEquals(flat.next(), col.next());
      flat.skip(2L * n + 4);
    }
  }

  public void testColumns() {
    checkColumn(new A179770(), new A179761(), 4);
    checkColumn(new A179775(), new A179762(), 4);
    checkColumn(new A179830(), new A179763(), 1);
  }

  private static void checkXor(final Sequence result, final Sequence shortWords, final Sequence longWords, final int lag) {
    longWords.skip(lag);
    for (int n = 1; n <= 100; ++n) {
      final String small = shortWords.next().toString(2);
      final String large = longWords.next().toString(2);
      final StringBuilder bits = new StringBuilder();
      for (int j = 0; j < large.length(); ++j) {
        final int i = j - lag;
        final char bit = i >= 0 && i < small.length() ? small.charAt(i) : '0';
        bits.append(bit == large.charAt(j) ? '0' : '1');
      }
      assertEquals(new Z(bits, 2), result.next());
    }
  }

  public void testAlignedXor() {
    checkXor(new A376402(), new A122242(), new A122242(), 1);
    checkXor(new A376415(), new A122245(), new A122245(), 4);
  }
}
