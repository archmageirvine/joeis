package irvine.oeis.a357;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A357384 Expansion of 1 / (1 + Sum_{k&gt;=1}(-x)^Lucas(k)).
 * @author Gregory Morse
 */
public class A357384 extends Sequence0 {

  private final ArrayList<Z> mTerms = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mTerms.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; ; ++k) {
      final long l = Functions.LUCAS.l(k);
      if (l > n) {
        mTerms.add(sum);
        return sum;
      }
      sum = sum.signedAdd((l & 1) != 0, mTerms.get(n - (int) l));
    }
  }
}
