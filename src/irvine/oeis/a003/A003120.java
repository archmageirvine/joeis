package irvine.oeis.a003;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A003120 Number of rooted trees with n nodes and omega-valency 1.
 * @author Sean A. Irvine
 */
public class A003120 extends Sequence1 {

  // After N. J. A. Sloane

  private static final PolynomialRing<Z> RING = new PolynomialRing<>("y", Integers.SINGLETON);
  private final List<Polynomial<Z>> mTrees = new ArrayList<>();
  private final List<Polynomial<Z>> mForests = new ArrayList<>();
  private final List<Polynomial<Z>> mLogDerivative = new ArrayList<>();

  {
    mTrees.add(RING.zero());
    mForests.add(RING.one());
    mLogDerivative.add(RING.zero());
  }

  @Override
  public Z next() {
    final int n = mTrees.size();
    // Root a multiset of trees. Subtract one from the total valency,
    // except that a single branch of valency one retains valency one.
    final Polynomial<Z> tree;
    if (n == 1) {
      tree = RING.x();
    } else {
      final Z unary = mTrees.get(n - 1).coeff(1);
      tree = RING.add(mForests.get(n - 1).shift(-2).shift(1), RING.monomial(unary, 1));
    }
    mTrees.add(tree);
    // Euler transform in size, marking valency by y.
    Polynomial<Z> log = RING.zero();
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        log = RING.add(log, RING.multiply(mTrees.get(d).substitutePower(n / d), Z.valueOf(d)));
      }
    }
    mLogDerivative.add(log);
    Polynomial<Z> sum = RING.zero();
    for (int j = 1; j <= n; ++j) {
      sum = RING.add(sum, RING.multiply(mLogDerivative.get(j), mForests.get(n - j)));
    }
    final Polynomial<Z> forest = RING.empty();
    for (final Z z : sum) {
      forest.add(z.divide(n));
    }
    mForests.add(forest);
    return tree.coeff(1);
  }
}
