package irvine.oeis.a036;

import irvine.math.group.PolynomialRing;
import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A036371 Number of ternary rooted trees with n nodes and height at most 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A036371 extends FiniteSequence {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);

  /**
   * Construct the sequence.
   * @param arity maximum number of children
   * @param height height
   * @param exact require the specified height to be attained
   */
  protected A036371(final int arity, final int height, final boolean exact) {
    super(0, FINITE, new Z[0]);
    final CycleIndex index = SymmetricGroup.create(arity).cycleIndex();
    Polynomial<Q> trees = RING.one();
    for (int h = 1; h <= height; ++h) {
      // Multisets of children padded with empty trees.
      final Polynomial<Q> children = index.apply(trees, arity * trees.degree());
      final Polynomial<Q> next = RING.add(RING.one(), children.shift(1));
      trees = exact && h == height ? RING.subtract(next, trees) : next;
    }
    for (final Q c : trees) {
      add(c.toZ());
    }
  }

  /** Construct the sequence. */
  public A036371() {
    this(3, 3, false);
  }
}
