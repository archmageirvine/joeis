package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.oeis.a123.A123713;
import irvine.oeis.a123.A123714;
import irvine.oeis.a129.A129605;
import irvine.oeis.a129.A129606;
import irvine.oeis.a154.A154125;
import irvine.oeis.a154.A154126;
import junit.framework.TestCase;

/**
 * Test the inverse relations of the non-recursive rewrites.
 * @author Gregory Morse
 */
public class CatalanCatalogRowsTest extends TestCase {

  private void checkInverse(final Sequence left, final Sequence right) {
    final List<Integer> first = new ArrayList<>();
    final List<Integer> second = new ArrayList<>();
    int size = 0;
    for (final int end : new int[] {1, 2, 4, 9, 23, 65, 197, 626}) {
      while (size < end) {
        first.add(left.next().intValueExact());
        second.add(right.next().intValueExact());
        ++size;
      }
      for (int k = 0; k < end; ++k) {
        assertEquals(k, first.get(second.get(k)).intValue());
        assertEquals(k, second.get(first.get(k)).intValue());
      }
    }
  }

  public void testInverses() {
    checkInverse(new A123713(), new A123714());
    checkInverse(new A129605(), new A129606());
    checkInverse(new A154125(), new A154125());
    checkInverse(new A154126(), new A154126());
  }
}
