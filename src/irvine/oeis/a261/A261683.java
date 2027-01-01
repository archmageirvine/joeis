package irvine.oeis.a261;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A261683 Number of permutations p of {1..2n} such that  p[2k-1]&lt;p[2k] &lt;=&gt; p[2k]&lt;p[2k+1].
 * @author Gregory Morse
 */
public class A261683 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    // Clear the denominator of 2x(exp(x)-1)/(2+x+(2-x)exp(x)), x = sqrt(2) z.
    final int n = mTerms.size() + 1;
    Z sum = Z.valueOf(n).shiftLeft(n);
    for (int k = 2; k < n; ++k) {
      sum = sum.add(Binomial.binomial(2L * n, 2L * k).multiply(k - 1).shiftLeft(k - 1).multiply(mTerms.get(n - k - 1)));
    }
    mTerms.add(sum);
    return sum;
  }
}
