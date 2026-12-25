package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A090753 Coefficients of power series A(x) such that n-th term of A(x)^n = n!*n*x^(n-1), for n&gt;0.
 * @author Gregory Morse
 */
public class A090753 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z term;
    if (n < 2) {
      term = n == 0 ? Z.ONE : Z.TWO;
    } else {
      term = mTerms.get(n - 1).multiply(n - 1);
      for (int k = 2; k < n - 1; ++k) {
        term = term.add(mTerms.get(k).multiply(mTerms.get(n - k)).multiply(k - 1));
      }
    }
    mTerms.add(term);
    return term;
  }
}
