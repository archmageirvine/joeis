package irvine.oeis.a135;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A135346 a(0)=1. a(n) = Sum_{k=1..n} a(n-d(k)), where d(k) = A000005(k) (the number of positive divisors of k).
 * @author Gregory Morse
 */
public class A135346 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mTerms.get(n - Functions.SIGMA0.i(k)));
    }
    mTerms.add(sum);
    return sum;
  }
}
