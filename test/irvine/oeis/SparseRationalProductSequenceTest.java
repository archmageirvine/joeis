package irvine.oeis;

import java.util.function.IntFunction;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.SparseRationalProductSequence.Term;

import junit.framework.TestCase;

/**
 * Tests for sparse rational products.
 * @author Gregory Morse
 */
public class SparseRationalProductSequenceTest extends TestCase {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private static final int LIMIT = 80;

  private void check(final Sequence seq, final IntFunction<Polynomial<Z>> numerator, final IntFunction<Polynomial<Z>> denominator) {
    Polynomial<Z> a = RING.one();
    Polynomial<Z> b = RING.one();
    for (int k = 1; k <= LIMIT; ++k) {
      a = RING.multiply(a, numerator.apply(k), LIMIT);
      b = RING.multiply(b, denominator.apply(k), LIMIT);
    }
    final Polynomial<Z> expected = RING.series(a, b, LIMIT);
    for (int n = seq.getOffset(); n <= LIMIT; ++n) {
      assertEquals("n=" + n, expected.coeff(n), seq.next());
    }
  }

  public void testFixedPolynomial() {
    final Sequence seq = new SparseRationalProductSequence(1, new int[] {1, 0, -1}, new int[] {-2});
    check(seq, k -> RING.subtract(RING.add(RING.one(), RING.monomial(Z.ONE, k)), RING.monomial(Z.ONE, 3 * k)),
      k -> RING.subtract(RING.one(), RING.monomial(Z.TWO, k)));
  }

  public void testCancellationAndRepeatedDegree() {
    final Sequence seq = new SparseRationalProductSequence(0,
      new Term[] {new Term(0, 1, -1, 0), new Term(1, 0, 1), new Term(k -> (long) k * k, k -> 2)},
      new Term[] {new Term(0, 1, -1, 0)});
    check(seq, k -> RING.add(RING.add(RING.subtract(RING.one(), RING.monomial(Z.valueOf(k), 1)),
      RING.monomial(Z.ONE, k)), RING.monomial(Z.TWO, k * k)),
      k -> RING.subtract(RING.one(), RING.monomial(Z.valueOf(k), 1)));
  }

  public void testWeightedBinomials() {
    for (final boolean plus : new boolean[] {false, true}) {
      final Sequence seq = new WeightedBinomialProductSequence(k -> (k & 1) == 1 ? 2 : -1, plus);
      final IntFunction<Polynomial<Z>> factor = k -> RING.add(RING.one(), RING.monomial(plus ? Z.ONE : Z.NEG_ONE, k));
      check(seq, k -> RING.pow(factor.apply(k), ((k & 1) == 1) == plus ? (plus ? 2 : 1) : 0, LIMIT),
        k -> RING.pow(factor.apply(k), ((k & 1) == 1) != plus ? (plus ? 1 : 2) : 0, LIMIT));
    }
  }
}
