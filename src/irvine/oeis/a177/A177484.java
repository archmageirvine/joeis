package irvine.oeis.a177;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A177484 The number of permutations having one non-overlapping occurrence of 122'1'.
 * @author Georg Fischer
 */
public class A177484 extends Sequence0 {

  private final ArrayList<Z> mF = new ArrayList<>();
  private Z mSquare = Z.ZERO;

  private static final int[] PERIOD = {2, 1, -2, -1};

  @Override
  public Z next() {
    // The e.g.f. is F + (x-1)*F^2, where
    // 4*F*cos(x) = 2*cos(x) + 2*exp(x) + (1+exp(2*x))*sin(x).
    final int n = mF.size();
    Z t = Z.TWO;
    for (int k = 1; k <= n; k += 2) {
      final Z term = Binomial.binomial(n, k).shiftLeft(n - k);
      t = (k & 2) == 0 ? t.add(term) : t.subtract(term);
    }
    t = t.add(PERIOD[n & 3]);
    Z f = t.divide(4);
    for (int k = 2; k <= n; k += 2) {
      final Z term = Binomial.binomial(n, k).multiply(mF.get(n - k));
      f = (k & 2) == 0 ? f.subtract(term) : f.add(term);
    }
    mF.add(f);
    final Z res = f.add(mSquare.multiply(n));
    mSquare = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      mSquare = mSquare.add(Binomial.binomial(n, k).multiply(mF.get(k)).multiply(mF.get(n - k)));
    }
    return res.subtract(mSquare);
  }
}
