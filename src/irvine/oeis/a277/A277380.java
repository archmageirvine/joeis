package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A277380 a(n) = Sum_{k&gt;=1} H_n(k-1)/2^k, where H_n(x) is n-th Hermite polynomial.
 * @author Gregory Morse
 */
public class A277380 extends Sequence0 {
  private final List<Z> mValues = new ArrayList<>();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z term = Z.ZERO;
    if ((mN & 1) == 0) {
      term = Functions.FACTORIAL.z(mN).divide(Functions.FACTORIAL.z(mN / 2));
      if ((mN & 2) != 0) {
        term = term.negate();
      }
    }
    for (int j = 1; j <= mN; ++j) {
      term = term.add(Binomial.binomial(mN, j).multiply(mValues.get(mN - j)).shiftLeft(j));
    }
    mValues.add(term);
    return term;
  }
}
