package irvine.oeis.a292;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a101.A101296;

/**
 * A292258 a(1) = 1; for n &gt; 1, a(n) = prime(A101296(n)-1) * a(floor(n/2)).
 * @author Gregory Morse
 */
public class A292258 extends Sequence1 {

  private final A101296 mSignature = new A101296();
  private final List<Z> mTerms = new ArrayList<>(List.of(Z.ONE));

  @Override
  public Z next() {
    final int n = mTerms.size();
    final int k = mSignature.next().intValueExact();
    final Z t = n == 1 ? Z.ONE : Functions.PRIME.z(k - 1).multiply(mTerms.get(n / 2));
    mTerms.add(t);
    return t;
  }
}
