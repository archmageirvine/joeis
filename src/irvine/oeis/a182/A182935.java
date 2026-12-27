package irvine.oeis.a182;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A182935 Numerators of an asymptotic series for the factorial function (Stirling's formula with half-shift).
 * @author Gregory Morse
 */
public class A182935 extends Sequence0 {

  private final List<Q> mTerms = new ArrayList<>(List.of(Q.ONE));
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Q sum = Q.ZERO;
    for (int j = 2; j <= mN + 1; j += 2) {
      final Q b = Functions.BERNOULLI.q(j).multiply(Q.ONE.divide(Z.ONE.shiftLeft(j - 1L)).subtract(Q.ONE));
      sum = sum.add(b.multiply(mTerms.get(mN - j + 1)).divide(j));
    }
    final Q term = sum.divide(mN);
    mTerms.add(term);
    return term.num();
  }
}
