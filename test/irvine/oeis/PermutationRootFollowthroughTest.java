package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a102.A102568;
import irvine.oeis.a102.A102569;
import irvine.oeis.a102.A102570;
import irvine.oeis.a102.A102571;
import irvine.oeis.a143.A143051;
import irvine.oeis.a143.A143052;
import irvine.oeis.a143.A143053;
import irvine.oeis.a143.A143054;
import junit.framework.TestCase;

/**
 * Verify the permutations and their compositions independently.
 * @author Gregory Morse
 */
public class PermutationRootFollowthroughTest extends TestCase {

  public void testSquares() {
    final A143051 seq = new A143051();
    final A143052 inverse = new A143052();
    final A143053 square = new A143053();
    final A143054 inverseSquare = new A143054();
    final Set<Integer> used = new HashSet<>();
    int root = 0;
    for (int n = 0; n < 800; ++n) {
      int k = 0;
      while (k < root * root && used.contains(k)) {
        ++k;
      }
      if (n != 0 && k == root * root) {
        ++root;
        k = root * root;
      }
      assertTrue(used.add(k));
      assertEquals(Z.valueOf(k), seq.next());
      assertEquals(Z.valueOf(n), inverse.a(k));
      assertEquals(Z.valueOf(n), inverseSquare.a(square.a(n)));
    }
    final Z s = Z.ONE.shiftLeft(200);
    assertEquals(s.add(1).square(), seq.a(s.square().add(1)));
    assertEquals(s.square().add(1), inverse.a(s.add(1).square()));
  }

  public void testGreedyDoubling() {
    final int[] values = new int[1501];
    final int[] positions = new int[3001];
    final A102568 seq = new A102568();
    final A102569 inverse = new A102569();
    final A102570 square = new A102570();
    final A102571 inverseSquare = new A102571();
    for (int n = 1; n < values.length; ++n) {
      final int k;
      if (n > 2 && values[n - 1] == values[n - 2] + 1) {
        k = 2 * values[n - 1];
      } else {
        int least = 1;
        while (positions[least] != 0) {
          ++least;
        }
        k = least;
      }
      assertEquals(0, positions[k]);
      positions[k] = n;
      values[n] = k;
      assertEquals(Z.valueOf(k), seq.next());
    }
    for (int n = 1; n <= 200; ++n) {
      assertTrue(positions[n] > 0);
      assertEquals(Z.valueOf(positions[n]), inverse.next());
      assertEquals(Z.valueOf(values[values[n]]), square.next());
      assertEquals(Z.valueOf(positions[positions[n]]), inverseSquare.next());
    }
  }
}
