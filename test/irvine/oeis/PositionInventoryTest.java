package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for positional inventory rows.
 * @author Gregory Morse
 */
public class PositionInventoryTest extends TestCase {

  private void check(final PositionInventory.Mode mode, final IntUnaryOperator key, final boolean all, final boolean reverse) {
    final Sequence seq = new PositionInventory(mode);
    final List<Integer> history = new ArrayList<>();
    List<Integer> older = List.of(1);
    List<Integer> row = List.of(1);
    for (int n = 1; n <= 12; ++n) {
      for (final int k : row) {
        assertEquals(Z.valueOf(k), seq.next());
      }
      if (all) {
        history.addAll(row);
      } else {
        history.clear();
        if (n == 1) {
          continue;
        }
        history.addAll(reverse ? row : older);
        history.addAll(reverse ? older : row);
      }
      final List<Integer> next = new ArrayList<>();
      for (int k = 1; k <= history.size(); ++k) {
        next.add(k);
      }
      next.sort(Comparator.comparingInt(k -> key.applyAsInt(history.get(k - 1))));
      older = row;
      row = next;
    }
  }

  public void testAllRows() {
    check(PositionInventory.Mode.BINARY_LENGTH, k -> Integer.toBinaryString(k).length(), true, false);
    check(PositionInventory.Mode.ODD_PART, k -> {
      int v = k;
      while ((v & 1) == 0) {
        v /= 2;
      }
      return v;
    }, true, false);
  }

  public void testTwoRows() {
    check(PositionInventory.Mode.FORWARD, k -> k, false, false);
    check(PositionInventory.Mode.REVERSE, k -> k, false, true);
  }
}
