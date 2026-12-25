package irvine.oeis.a180;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A180874 Lassalle's sequence connected with Catalan numbers and Narayana polynomials.
 * @author Gregory Morse
 */
public class A180874 extends Sequence1 {

  private final ArrayList<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size() + 1;
    Z total = Functions.CATALAN.z(n);
    for (int j = 1; j < n; ++j) {
      final Z term = Binomial.binomial(2L * n - 1, 2L * j - 1).multiply(mTerms.get(j - 1)).multiply(Functions.CATALAN.z(n - j));
      total = (j & 1) == 0 ? total.add(term) : total.subtract(term);
    }
    if ((n & 1) == 0) {
      total = total.negate();
    }
    mTerms.add(total);
    return total;
  }
}
