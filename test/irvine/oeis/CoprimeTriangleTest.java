package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import irvine.math.function.Functions;
import irvine.oeis.CoprimeTriangleSequence.Measure;
import irvine.oeis.CoprimeTriangleSequence.Order;
import junit.framework.TestCase;

/**
 * Test the coprime-pair merge against independent integer triangle enumeration.
 * @author Gregory Morse
 */
public class CoprimeTriangleTest extends TestCase {

  public void testSideOrder() {
    final List<int[]> triangles = new ArrayList<>();
    for (int c = 1; c <= 45; ++c) {
      for (int a = 1; a < c * c; ++a) {
        final int prod = a * (a + c);
        final int b = (int) Math.sqrt(prod);
        if (b * b == prod && a + b > c && b + c > a && Functions.GCD.i(a, b, c) == 1) {
          triangles.add(new int[] {c, b, a});
        }
      }
    }
    triangles.sort(Comparator.comparingInt((int[] t) -> t[0]).thenComparingInt(t -> t[1]));
    final Sequence seq = new CoprimeTriangleSequence(Order.COMMON_SIDE, Measure.TRIPLE);
    for (final int[] triangle : triangles) {
      for (final int side : triangle) {
        assertEquals(side, seq.next().intValueExact());
      }
    }
    assertTrue(seq.next().intValueExact() > 45);
  }

  public void testReciprocals() {
    final Sequence seqB = new CoprimeTriangleSequence(Order.RECIPROCAL, Measure.RECIPROCAL_B);
    final Sequence seqC = new CoprimeTriangleSequence(Order.RECIPROCAL, Measure.RECIPROCAL_C);
    for (int a = 2; a <= 100; ++a) {
      for (int b = 1; b < a; ++b) {
        final int c = a * b / (a + b);
        if (a * b == c * (a + b) && Functions.GCD.i(a, b, c) == 1) {
          assertEquals(b, seqB.next().intValueExact());
          assertEquals(c, seqC.next().intValueExact());
        }
      }
    }
  }
}
