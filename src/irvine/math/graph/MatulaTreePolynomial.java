package irvine.math.graph;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * Counting polynomials for a rooted tree given by its Matula-Goebel number.
 * @author Gregory Morse
 */
public enum MatulaTreePolynomial {
  /** Matchings by number of edges. */
  MATCHING,
  /** Independent vertex sets by size. */
  INDEPENDENT,
  /** Maximal independent vertex sets by size. */
  MAXIMAL_INDEPENDENT,
  /** Dominating vertex sets by size. */
  DOMINATING,
  /** Nonempty subtrees by number of vertices. */
  SUBTREE,
  /** Vertex sets by number of connected components. */
  COMPONENTS;

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);

  private static final class Counts {
    private Polynomial<Z> mWith = RING.x();
    private Polynomial<Z> mWithout = RING.one();
    private Polynomial<Z> mPending = RING.zero();

    private Polynomial<Z> total() {
      return RING.add(mWith, mWithout);
    }
  }

  private Counts count(final MatulaTree.Node root) {
    final Counts p = new Counts();
    if (this == MATCHING) {
      p.mWith = RING.zero();
    } else if (this == SUBTREE) {
      p.mWithout = RING.zero();
    }
    Polynomial<Z> noChild = RING.one();
    for (final MatulaTree.Node child : root.children()) {
      final Counts q = count(child);
      final Polynomial<Z> total = q.total();
      switch (this) {
        case MATCHING:
          // Either the root was already matched or this edge matches it.
          p.mWith = RING.add(RING.multiply(p.mWith, total), RING.multiply(p.mWithout, q.mWithout).shift(1));
          p.mWithout = RING.multiply(p.mWithout, total);
          break;
        case SUBTREE:
          p.mWith = RING.multiply(p.mWith, RING.add(RING.one(), q.mWith));
          p.mWithout = RING.add(p.mWithout, total);
          break;
        case COMPONENTS:
          // Joining two selected vertices merges their components.
          p.mWith = RING.multiply(p.mWith, RING.add(q.mWithout, q.mWith.shift(-1)));
          p.mWithout = RING.multiply(p.mWithout, total);
          break;
        default:
          // A selected parent can cover an undominated child. For an
          // independent set it cannot be adjacent to a selected child.
          final Polynomial<Z> allowed = this == DOMINATING ? total : q.mWithout;
          p.mWith = RING.multiply(p.mWith, RING.add(allowed, q.mPending));
          p.mWithout = RING.multiply(p.mWithout, total);
          noChild = RING.multiply(noChild, q.mWithout);
          break;
      }
    }
    if (this == DOMINATING || this == MAXIMAL_INDEPENDENT) {
      // A maximal independent set is precisely an independent dominating set.
      p.mPending = noChild;
      p.mWithout = RING.subtract(p.mWithout, noChild);
    }
    return p;
  }

  /**
   * Count configurations by size.
   * @param n Matula-Goebel number
   * @return generating polynomial
   */
  public Polynomial<Z> polynomial(final long n) {
    return count(new MatulaTree(n).root()).total();
  }

  /**
   * Restrict to configurations containing or excluding the root.
   * @param n Matula-Goebel number
   * @param withRoot whether the root must be selected
   * @return generating polynomial
   */
  public Polynomial<Z> polynomial(final long n, final boolean withRoot) {
    final Counts p = count(new MatulaTree(n).root());
    return withRoot ? p.mWith : p.mWithout;
  }

  /**
   * Count all configurations.
   * @param n Matula-Goebel number
   * @return sum of coefficients
   */
  public Z total(final long n) {
    return RING.eval(polynomial(n), Z.ONE);
  }

  /**
   * Count configurations with a prescribed root status.
   * @param n Matula-Goebel number
   * @param withRoot whether the root must be selected
   * @return sum of coefficients
   */
  public Z total(final long n, final boolean withRoot) {
    return RING.eval(polynomial(n, withRoot), Z.ONE);
  }

  /**
   * Total size over all configurations.
   * @param n Matula-Goebel number
   * @return sum of sizes
   */
  public Z totalSize(final long n) {
    return RING.eval(RING.diff(polynomial(n)), Z.ONE);
  }
}
