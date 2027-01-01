package irvine.oeis.a361;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A361908 Positive integers &gt; 1 whose prime indices satisfy (maximum) = 2*(minimum).
 * @author Gregory Morse
 */
public class A361908 extends Sequence1 {

  private final List<Z> mTerms = new ArrayList<>();
  private Z mLimit = Z.ONE;
  private int mPosition = 0;

  private void generate(final Z n, final int first, final int last, final Z limit) {
    if (n.compareTo(mLimit) > 0) {
      mTerms.add(n);
    }
    for (int k = first; k <= last; ++k) {
      final Z next = n.multiply(Functions.PRIME.z(k));
      if (next.compareTo(limit) > 0) {
        break;
      }
      generate(next, k, last, limit);
    }
  }

  @Override
  public Z next() {
    while (mPosition == mTerms.size()) {
      mTerms.clear();
      mPosition = 0;
      final Z limit = mLimit.multiply2();
      // Fix both extreme factors, then insert the remaining factors in order.
      for (int i = 1; ; ++i) {
        final Z n = Functions.PRIME.z(i).multiply(Functions.PRIME.z(2 * i));
        if (n.compareTo(limit) > 0) {
          break;
        }
        generate(n, i, 2 * i, limit);
      }
      Collections.sort(mTerms);
      mLimit = limit;
    }
    return mTerms.get(mPosition++);
  }
}
