package irvine.oeis.a329;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a108.A108951;

/**
 * A329345 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A246277(A329044(i)) = A246277(A329044(j)) for all i, j.
 * @author Gregory Morse
 */
public class A329345 extends Sequence1 {

  private final Map<List<Z>, Z> mLabels = new HashMap<>();
  private final A108951 mInflation = new A108951();
  private long mN = 0;

  @Override
  public Z next() {
    final List<Z> digits = new ArrayList<>();
    if (++mN > 1) {
      // The greatest prime factor p contributes p# to A108951. Cancel it
      // before extracting digits in successive prime radices after p.
      long p = Functions.GPF.l(mN);
      Z x = mInflation.a(mN / p);
      while (!x.isZero()) {
        p = Functions.NEXT_PRIME.l(p);
        final Z[] qr = x.divideAndRemainder(Z.valueOf(p));
        digits.add(qr[1]);
        x = qr[0];
      }
    }
    // A064989 and A246277 shift the support to start at 2, then divide
    // by 2. Equality is thus exactly equality of these exponent lists.
    return mLabels.computeIfAbsent(digits, k -> Z.valueOf(mLabels.size() + 1));
  }
}
