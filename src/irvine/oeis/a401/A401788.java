package irvine.oeis.a401;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A401788 Number of connected unlabeled Eulerian cactus graphs on 2n+1 vertices in which every cycle has odd length.
 * @author Gregory Morse
 */
public class A401788 extends Sequence0 {

  private final List<Z> mR = new ArrayList<>();
  private final List<Z> mSquared = new ArrayList<>();
  private final List<Z> mS = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mT = new ArrayList<>(List.of(Z.ONE));
  private final List<Z> mDerivative = new ArrayList<>();
  private final EulerTransform mRoot = new EulerTransform(0, new LambdaSequence(1, this::block), 1);
  private int mN = -1;

  private Z block(final long degree) {
    // In t=x^2 with R(x)=x*r(t), S=1/(1-t*r(t)^2), T=1/(1-t*r(t^2)).
    final int n = Math.toIntExact(degree);
    Z s = Z.ZERO;
    Z t = Z.ZERO;
    for (int j = 0; j < n; ++j) {
      s = s.add(mSquared.get(j).multiply(mS.get(n - 1 - j)));
      if ((j & 1) == 0) {
        t = t.add(mR.get(j / 2).multiply(mT.get(n - 1 - j)));
      }
    }
    mS.add(s);
    mT.add(t);
    return s.add(t).divide2();
  }

  @Override
  public Z next() {
    ++mN;
    final Z r = mRoot.next();
    mR.add(r);
    Z sq = Z.ZERO;
    for (int j = 0; j < mN - j; ++j) {
      sq = sq.add(mR.get(j).multiply(mR.get(mN - j)));
    }
    sq = sq.multiply2();
    if ((mN & 1) == 0) {
      sq = sq.add(mR.get(mN / 2).square());
    }
    mSquared.add(sq);
    Z u = Z.ZERO;
    Z derivative = Z.ZERO;
    for (int j = 0; j <= mN; ++j) {
      final Z rt = mR.get(j).multiply(mS.get(mN - j));
      u = u.add(rt);
      derivative = derivative.add(rt.multiply(2L * j + 1));
    }
    // d/dx arctanh(R(x)) = R'(x) S(x^2).
    mDerivative.add(derivative);
    final long k = 2L * mN + 1;
    Z cycle = Z.ZERO;
    for (long d = 1; d <= k; d += 2) {
      if (k % d == 0) {
        cycle = cycle.add(Functions.PHI.z(d).multiply(mDerivative.get((int) ((k / d - 1) / 2))));
      }
    }
    return r.multiply2().subtract(u).multiply(k).add(cycle).divide(2 * k);
  }
}
