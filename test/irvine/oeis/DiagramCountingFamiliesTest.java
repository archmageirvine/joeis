package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a000.A000108;
import irvine.oeis.a001.A001147;
import irvine.oeis.a286.A286781;
import irvine.oeis.a286.A286782;
import irvine.oeis.a286.A286783;
import irvine.oeis.a286.A286784;
import irvine.oeis.a286.A286785;
import irvine.oeis.a286.A286788;
import irvine.oeis.a286.A286794;
import irvine.oeis.a286.A286795;
import irvine.oeis.a286.A286796;
import irvine.oeis.a286.A286797;
import irvine.oeis.a286.A286798;
import irvine.oeis.a286.A286799;
import irvine.oeis.a287.A287033;
import irvine.oeis.a287.A287039;
import junit.framework.TestCase;

/**
 * Tests relating the diagram count triangles, their specializations and projections.
 * @author Gregory Morse
 */
public class DiagramCountingFamiliesTest extends TestCase {

  public void testHedinDiagrams() {
    final A286781 selfEnergy = new A286781();
    final A286782 vertex = new A286782();
    final A286783 polarization = new A286783();
    final A286794 rowSums = new A286794();
    final A287039 vertexRowSums = new A287039();
    final A000108 catalan = new A000108();
    final A001147 doubleFactorial = new A001147();
    doubleFactorial.next();
    Z previousSum = Z.ONE;
    for (int n = 0; n <= 12; ++n) {
      Z sum = Z.ZERO;
      Z alternating = Z.ZERO;
      Z polarizationSum = n == 0 ? Z.ONE : Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        final Z term = selfEnergy.a(n, k);
        assertEquals(term.multiply(2L * n + 1), vertex.triangleElement(n + 1, k));
        sum = sum.add(term);
        alternating = (k & 1) == 0 ? alternating.add(term) : alternating.subtract(term);
        if (n > 0 && k < n) {
          polarizationSum = polarizationSum.add(polarization.triangleElement(n, k));
        }
      }
      assertEquals(catalan.next(), alternating);
      assertEquals(doubleFactorial.next(), polarization.triangleElement(n, 0));
      assertEquals(sum, polarizationSum);
      assertEquals(sum, rowSums.next());
      assertEquals(n == 0 ? Z.ONE : previousSum.multiply(2L * n - 1), vertexRowSums.next());
      previousSum = sum;
    }
  }

  public void testDiagramColumns() {
    final A286781 selfEnergy = new A286781();
    final A286788 column = new A286788();
    final A287033 vertexColumn = new A287033();
    for (int n = 3; n <= 12; ++n) {
      final Z term = selfEnergy.a(n, 3);
      assertEquals(term, column.next());
      assertEquals(term.multiply(2L * n + 1), vertexColumn.next());
    }
  }

  public void testGWDiagrams() {
    final A286784 selfEnergy = new A286784();
    final A286785 polarization = new A286785();
    final A000108 catalan = new A000108();
    catalan.next();
    for (int n = 0; n <= 12; ++n) {
      assertEquals(selfEnergy.a(n + 1, 0), polarization.triangleElement(n, 0));
      assertEquals(catalan.next(), polarization.triangleElement(n, 0));
    }
  }

  public void testSkeletonDiagrams() {
    final A286795 vertex = new A286795();
    final A286796 dressed = new A286796();
    final A286798 unscreened = new A286798();
    final A286797 dressedSums = new A286797();
    final A286799 unscreenedSums = new A286799();
    final A000108 catalan = new A000108();
    for (int n = 0; n <= 12; ++n) {
      assertEquals(vertex.triangleElement(n, 0), dressed.a(n, 0));
      assertEquals(vertex.triangleElement(n, 0), unscreened.triangleElement(n, 0));
      Z sum = Z.ZERO;
      Z unscreenedSum = Z.ZERO;
      Z alternating = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        sum = sum.add(dressed.a(n, k));
        final Z v = unscreened.triangleElement(n, k);
        unscreenedSum = unscreenedSum.add(v);
        alternating = (k & 1) == 0 ? alternating.add(v) : alternating.subtract(v);
      }
      assertEquals(sum, dressedSums.next());
      assertEquals(unscreenedSum, unscreenedSums.next());
      assertEquals(catalan.next(), alternating);
    }
  }
}
