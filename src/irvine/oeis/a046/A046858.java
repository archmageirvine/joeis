package irvine.oeis.a046;

import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.HararyMultiply;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A046858 Irregular triangle read by rows: T(n,k) = number of directed graphs-with-loops with n nodes and k arcs (n &gt;= 0, 0 &lt;= k &lt;= n^2).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A046858 extends BaseTriangle {

  private int mN = -1;
  private Polynomial<Q> mArcs;

  /** Construct the sequence. */
  public A046858() {
    super(0, 0, 0, n -> n * n + 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (mN != n) {
      final CycleIndex arcs = new CycleIndex();
      for (final MultivariateMonomial m : SymmetricGroup.create(n).cycleIndex().values()) {
        final MultivariateMonomial pairs = HararyMultiply.OP.op(m, m);
        // The same vertex permutation acts on both endpoints, so its
        // conjugacy-class weight is used once rather than squared.
        pairs.setCoefficient(m.getCoefficient());
        arcs.add(pairs);
      }
      mArcs = arcs.applyOnePlusXToTheN();
      mN = n;
    }
    return mArcs.coeff(k).toZ();
  }
}
