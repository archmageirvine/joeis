package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;
import irvine.oeis.gf.CompositionResidues;
import irvine.oeis.gf.ShiftedCompositionSum;
import junit.framework.TestCase;

/**
 * Tests for coefficient equations under repeated composition.
 * @author Gregory Morse
 */
public class CompositionEquationTest extends TestCase {

  private static final Series<Q> MOBIUS = new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return n <= 0 ? Q.ZERO : new Q(Z.THREE.pow(n - 1));
    }
  };

  private static Sequence mobiusRoot(final boolean exponential) {
    return new CompositionEquation(0, 0, 1, 3, exponential, 1) {
      @Override
      protected Z determine(final int n) {
        return solve(n, 3, SQ.subtract(MOBIUS, iterate(3)));
      }
    };
  }

  public void testMobius() {
    final Sequence ordinary = mobiusRoot(false);
    final Sequence exponential = mobiusRoot(true);
    assertEquals(Z.ZERO, ordinary.next());
    assertEquals(Z.ZERO, exponential.next());
    for (int n = 1; n <= 25; ++n) {
      assertEquals(Z.ONE, ordinary.next());
      assertEquals(Functions.FACTORIAL.z(n), exponential.next());
    }
  }

  public void testSquareResidues() {
    final Sequence root = new CompositionResidues(2, false) { };
    final Sequence companion = new CompositionResidues(2, true) { };
    final Z[] a = new Z[23];
    a[0] = Z.ZERO;
    for (int n = 1; n < a.length; ++n) {
      a[n] = root.next();
      final Z value = companion.next();
      assertTrue(value.equals(Z.ONE) || value.equals(Z.TWO));
      final Z[] b = new Z[n + 1];
      Arrays.fill(b, Z.ZERO);
      // Horner composition of the independently generated prefix.
      for (int k = n; k >= 0; --k) {
        for (int j = n; j >= 1; --j) {
          Z s = Z.ZERO;
          for (int i = 1; i <= j; ++i) {
            s = s.add(a[i].multiply(b[j - i]));
          }
          b[j] = s;
        }
        b[0] = a[k];
      }
      assertEquals(value, b[n]);
    }
  }

  public void testShiftedComposition() {
    final ShiftedCompositionSum a = new ShiftedCompositionSum(0) { };
    assertEquals(Z.ONE, a.shiftedCoefficient(2, 1));
    assertEquals(Z.ZERO, a.shiftedCoefficient(2, 2));
    assertEquals(Z.ONE, a.shiftedCoefficient(4, 3));
    assertEquals(Z.THREE, a.shiftedCoefficient(5, 3));
    assertEquals(Z.TWO, a.shiftedCoefficient(4, 1));
    assertEquals(Z.ONE, a.next());
    for (int n = 2; n <= 15; ++n) {
      Z s = Z.ZERO;
      for (int k = 1; k < n; ++k) {
        s = s.add(a.shiftedCoefficient(n, k));
      }
      assertEquals(s, a.next());
    }
  }
}
