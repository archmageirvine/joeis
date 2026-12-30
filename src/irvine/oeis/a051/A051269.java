package irvine.oeis.a051;

import irvine.math.group.SymmetricGroup;
import irvine.math.polynomial.HararyMultiply;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A051269 Number of self-complementary 3-place relations on a 2n-element set.
 * @author Gregory Morse
 */
public class A051269 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    mN += 2;
    Q sum = Q.ZERO;
    for (final MultivariateMonomial m : SymmetricGroup.create(mN).cycleIndex().values()) {
      // The same permutation acts on all three coordinates.
      final MultivariateMonomial t = HararyMultiply.OP.op(HararyMultiply.OP.op(m, m), m);
      t.setCoefficient(m.getCoefficient());
      sum = sum.add(t.eval(2, 0));
    }
    return sum.toZ();
  }
}
