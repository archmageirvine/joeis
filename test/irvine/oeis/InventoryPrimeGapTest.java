package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.oeis.a000.A000040;
import irvine.oeis.a118.A118534;
import irvine.oeis.a342.A342585;
import irvine.oeis.a347.A347317;
import irvine.oeis.a355.A355916;
import junit.framework.TestCase;

/**
 * Check inventory variants and prime levels directly against their definitions.
 * @author Gregory Morse
 */
public class InventoryPrimeGapTest extends TestCase {

  private void checkInventory(final Sequence seq, final boolean firstZero, final boolean withIndex) {
    final List<Integer> previous = new ArrayList<>();
    int index = 0;
    int maximum = -1;
    for (int k = 0; k < 500; ++k) {
      int count = 0;
      for (final int term : previous) {
        if (term == index) {
          ++count;
        }
      }
      assertEquals(count, seq.next().intValueExact());
      previous.add(count);
      if (withIndex) {
        assertEquals(index, seq.next().intValueExact());
        previous.add(index);
      }
      final boolean restart = firstZero ? count == 0 : index > maximum;
      maximum = Math.max(maximum, Math.max(count, withIndex ? index : 0));
      index = restart ? 0 : index + 1;
    }
  }

  public void testInventory() {
    checkInventory(new A342585(), true, false);
    checkInventory(new A347317(), false, false);
    checkInventory(new A355916(), true, true);
  }

  public void testPrimeLevel() {
    final Sequence primes = new A000040();
    final Sequence levels = new A118534();
    int p = primes.next().intValueExact();
    for (int n = 0; n < 100; ++n) {
      final int q = primes.next().intValueExact();
      int expected = p;
      while (expected > 0 && p % expected != q - p) {
        --expected;
      }
      assertEquals(expected, levels.next().intValueExact());
      p = q;
    }
  }
}
