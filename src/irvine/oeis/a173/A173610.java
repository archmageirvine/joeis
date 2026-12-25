package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A173610 Bisections are {b(n)*b(n+1), n&gt;=0} (shifted) and {b(n)^2, n&gt;=0} where {b(n), n&gt;=0} is the self-convolution of this sequence, with a(0)=1.
 * @author Gregory Morse
 */
public class A173610 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();
  private final List<Z> mConvolution = new ArrayList<>();

  private Z b(final int k) {
    while (mConvolution.size() <= k) {
      final int n = mConvolution.size();
      Z s = Z.ZERO;
      for (int j = 0; j <= n; ++j) {
        s = s.add(mTerms.get(j).multiply(mTerms.get(n - j)));
      }
      mConvolution.add(s);
    }
    return mConvolution.get(k);
  }

  @Override
  public Z next() {
    final int n = mTerms.size();
    final Z term = n == 0 ? Z.ONE : (n & 1) == 1 ? b(n / 2).square() : b(n / 2 - 1).multiply(b(n / 2));
    mTerms.add(term);
    return term;
  }
}
