package irvine.oeis.a384;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.PrimeSignatureFilterSequence;
import irvine.oeis.Sequence1;

/**
 * A384564 a(n) = the least natural number not already in the sequence whose prime signature is conjugate to that of n.
 * @author Gregory Morse
 */
public class A384564 extends Sequence1 {

  private final Map<String, PrimeSignatureFilterSequence> mSources = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    final int[] e = FactorUtils.sortedPrimeSignature(Z.valueOf(++mN));
    final int[] dual = new int[e.length == 0 ? 0 : e[e.length - 1]];
    for (final int v : e) {
      for (int j = 0; j < v; ++j) {
        ++dual[j];
      }
    }
    return mSources.computeIfAbsent(Arrays.toString(dual), k -> new PrimeSignatureFilterSequence(s -> Arrays.equals(s, dual))).next();
  }
}
