package irvine.oeis.a107;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayList;
import java.util.List;

/**
 * A107354 To compute a(n) we first write down 2^n 1's in a row. Each row takes the right half of the previous row and each element in it equals sum of the elements in the previous row starting at the middle. The single element in the last row is a(n).
 * @author Gregory Morse
 */
public class A107354 extends Sequence0 {

  private final List<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z term;
    if (n < 2) {
      term = n == 0 ? Z.ONE : Z.ONE;
    } else {
      final Z p = Z.ONE.shiftLeft(n - 1);
      term = Binomial.binomial(p.add(n - 2L), n - 1);
      for (int k = 1; k < n - 1; ++k) {
        final Z upper = p.subtract(Z.ONE.shiftLeft(k)).add(n - k - 1L);
        term = term.subtract(mTerms.get(k).multiply(Binomial.binomial(upper, n - k)));
      }
    }
    mTerms.add(term);
    return term;
  }
}
