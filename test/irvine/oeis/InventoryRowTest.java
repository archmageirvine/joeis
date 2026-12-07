package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.oeis.a361.A361287;
import junit.framework.TestCase;

/**
 * Check the evolving row limit directly.
 * @author Gregory Morse
 */
public class InventoryRowTest extends TestCase {

  public void testLargestPreviousTerm() {
    final Sequence actual = new A361287();
    final List<Integer> terms = new ArrayList<>();
    int label = 0;
    int max = 0;
    for (int n = 0; n < 1000; ++n) {
      int count = 0;
      for (final int previous : terms) {
        if (previous == label) {
          ++count;
        }
      }
      assertEquals(count, actual.next().intValueExact());
      terms.add(count);
      max = Math.max(max, count);
      label = label < max ? label + 1 : 0;
    }
  }
}
