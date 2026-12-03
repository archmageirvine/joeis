package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a049.A049464;
import irvine.oeis.a082.A082582;
import irvine.oeis.a267.A267827;
import irvine.oeis.a278.A278990;
import irvine.oeis.a281.A281270;
import irvine.oeis.a286.A286783;
import irvine.oeis.a286.A286800;
import irvine.oeis.a287.A287029;
import irvine.oeis.a287.A287030;
import irvine.oeis.a287.A287040;
import irvine.oeis.a287.A287042;
import irvine.oeis.a287.A287045;
import irvine.oeis.a291.A291843;
import irvine.oeis.a291.A291844;
import irvine.oeis.a294.A294158;
import irvine.oeis.a294.A294159;
import irvine.oeis.a294.A294161;

import junit.framework.TestCase;

/**
 * Cross-check diagram and affine lambda term projections against the triangles.
 * @author Gregory Morse
 */
public class DiagramAndLambdaFamiliesTest extends TestCase {

  public void testQuenchedVertex() {
    final A286800 counts = new A286800();
    final A287029 sums = new A287029();
    final A049464 quenched = new A049464();
    quenched.next();
    for (int n = 1; n <= 14; ++n) {
      assertEquals(quenched.next(), counts.triangleElement(n, 0));
      Z sum = Z.ZERO;
      Z alt = Z.ZERO;
      for (int k = 0; k <= (2 * n - 1) / 3; ++k) {
        final Z term = counts.triangleElement(n, k);
        assertEquals(term, counts.next());
        sum = sum.add(term);
        alt = (k & 1) == 0 ? alt.add(term) : alt.subtract(term);
      }
      assertEquals((n & 1) == 0 ? Z.NEG_ONE : Z.ONE, alt);
      assertEquals(sum, sums.next());
    }
  }

  public void testChordDiagrams() {
    final A291843 diagrams = new A291843();
    final A291844 derived = new A291844();
    final A278990 loopless = new A278990();
    final A082582 alternate = new A082582();
    final A267827 diagonal = new A267827();
    final A294158 sums = new A294158();
    final A294159 altSums = new A294159();
    final A294161 column = new A294161();
    assertEquals(Z.ONE, diagonal.next());
    for (int n = 0; n <= 14; ++n) {
      assertEquals(loopless.next(), diagrams.triangleElement(n, 0));
      final Z expected = alternate.next();
      if (n > 1 && n % 3 == 1) {
        assertEquals(diagrams.triangleElement(n, 2 * ((n - 1) / 3)), diagonal.next());
      }
      Z sum = Z.ZERO;
      Z alt = Z.ZERO;
      Z baseAlt = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        final Z term = derived.triangleElement(n, k);
        sum = sum.add(term);
        alt = (k & 1) == 0 ? alt.add(term) : alt.subtract(term);
        final Z base = diagrams.triangleElement(n, k);
        baseAlt = (k & 1) == 0 ? baseAlt.add(base) : baseAlt.subtract(base);
      }
      assertEquals(sum, sums.next());
      assertEquals(altSums.next(), alt);
      if (n > 1) {
        assertEquals(expected, baseAlt);
        assertEquals(derived.triangleElement(n, 1), column.next());
      }
    }
  }

  public void testAffineLambdaTerms() {
    final A287030 ordinary = new A287030();
    final A287040 zeroSizeVariable = new A287040();
    final A281270 ordinaryClosed = new A281270();
    final A287045 zeroSizeVariableClosed = new A287045();
    for (int n = 0; n <= 24; ++n) {
      assertEquals(ordinaryClosed.next(), ordinary.triangleElement(n, 0));
      assertEquals(zeroSizeVariableClosed.next(), zeroSizeVariable.triangleElement(n, 0));
    }
  }

  public void testPolarizationColumn() {
    final A286783 table = new A286783();
    final A287042 col = new A287042();
    for (int n = 3; n < 15; ++n) {
      assertEquals(table.triangleElement(n, 2), col.next());
    }
  }
}
