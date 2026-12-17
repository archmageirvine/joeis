package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.DenominatorGfSequence;
import irvine.oeis.gf.EgfSequence;
import irvine.oeis.gf.GfSequence;
import irvine.oeis.gf.ImplicitSeriesSum;
import irvine.oeis.gf.IntegerGfSequence;
import junit.framework.TestCase;

/**
 * Tests for exact integer coefficients of algebraic generating functions.
 * @author Gregory Morse
 */
public class IntegerGfSequenceTest extends TestCase {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;

  public void testRadical() {
    final Sequence seq = new IntegerGfSequence(0, "(1 - sqrt(1 - 4*x))/(2*x)");
    for (int n = 0; n < 30; ++n) {
      assertEquals(Binomial.binomial(2L * n, n).divide(n + 1), seq.next());
    }
  }

  public void testReversion() {
    final Sequence seq = new IntegerGfSequence(1, "reversion(x*(1-x)^2)");
    for (int n = 1; n < 25; ++n) {
      assertEquals(Binomial.binomial(3L * n - 2, n - 1).divide(n), seq.next());
    }
  }

  public void testRejectFraction() {
    final Sequence seq = new IntegerGfSequence(0, "sqrt(1 + x)");
    assertEquals(Z.ONE, seq.next());
    try {
      seq.next();
      fail("The coefficient 1/2 should not be returned as an integer");
    } catch (final ArithmeticException expected) {
      assertTrue(expected.getMessage().contains("index 1"));
    }
  }

  public void testImplicitCatalan() {
    final Sequence seq = new ImplicitSeriesSum(1, false, Q::new, (k, a) -> SQ.powE(a, new Q(k))) { };
    for (int n = 0; n < 22; ++n) {
      assertEquals(Binomial.binomial(2L * n, n).divide(n + 1), seq.next());
    }
  }

  public void testImplicitExponential() {
    final Sequence seq = new ImplicitSeriesSum(1, true, Q::new,
      (k, a) -> SQ.divide(SQ.powE(a, new Q(k)), new Q(Functions.FACTORIAL.z(k)))) { };
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n < 22; ++n) {
      assertEquals(Z.valueOf(n + 1).pow(n - 1), seq.next());
    }
  }

  public void testImplicitSquare() {
    final Sequence seq = new ImplicitSeriesSum(2, false, Q::new,
      (k, a) -> SQ.monomial(new Q(Binomial.binomial(k + 3, 3)), 0)) { };
    for (int n = 0; n < 22; ++n) {
      assertEquals(Z.valueOf(n + 1), seq.next());
    }
  }

  public void testImplicitNonconstantInitialSummand() {
    final Sequence seq = new ImplicitSeriesSum(2, 1, false, Q::new, (k, a) -> k == 1 ? SQ.one() : SQ.zero()) { };
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n < 24; ++n) {
      final Z c = Functions.CATALAN.z(n - 1);
      assertEquals((n & 1) == 1 ? c : c.negate(), seq.next());
    }
  }

  public void testStep() {
    final GfSequence s = new EgfSequence(1, 2, "exp(2*x)");
    assertEquals(Z.valueOf(16), s.a(Z.TWO));
    assertEquals(Z.FOUR, s.next());
    assertEquals(s.a(2), s.next());
    final GfSequence d = new DenominatorGfSequence(0, 3, "exp(x)");
    assertEquals(Z.ONE, d.next());
    assertEquals(Z.SIX, d.a(1));
    assertEquals(d.a(1), d.next());
  }
}
