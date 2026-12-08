package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.NaturalInterspersion.Mode;
import irvine.oeis.a000.A000217;
import junit.framework.TestCase;

/**
 * Tests for directly constructed interspersion runs.
 * @author Gregory Morse
 */
public class NaturalInterspersionTest extends TestCase {

  public void testInterspersion() {
    final List<List<Integer>> rows = new ArrayList<>();
    final Sequence fractal = new NaturalInterspersion(1, new A000217().skip(1), Mode.FRACTAL);
    int index = 0;
    for (int length = 2; length <= 80; ++length) {
      for (int r = 1; r <= length; ++r) {
        while (rows.size() < r) {
          rows.add(new ArrayList<>());
        }
        rows.get(r - 1).add(++index);
        assertEquals(Z.valueOf(r), fractal.next());
      }
    }
    final Sequence reading = new NaturalInterspersion(1, new A000217().skip(1), Mode.ARRAY);
    final Sequence inverse = new NaturalInterspersion(1, new A000217().skip(1), Mode.INVERSE);
    final int[] reverse = new int[index + 1];
    int rank = 0;
    for (int diagonal = 1; diagonal <= 40; ++diagonal) {
      for (int r = 1; r <= diagonal; ++r) {
        final int value = rows.get(r - 1).get(diagonal - r);
        reverse[value] = ++rank;
        assertEquals(Z.valueOf(value), reading.next());
      }
    }
    for (int n = 1; n <= 80; ++n) {
      assertTrue(reverse[n] > 0);
      assertEquals(Z.valueOf(reverse[n]), inverse.next());
    }
  }
}
