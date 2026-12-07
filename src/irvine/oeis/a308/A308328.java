package irvine.oeis.a308;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a013.A013928;

/**
 * A308328 Inverse permutation to A308317.
 * @author Gregory Morse
 */
public class A308328 extends Sequence1 {

  private final A013928 mRank = new A013928();
  private long mN = 0;

  @Override
  public Z next() {
    final FactorSequence factors = Jaguar.factor(++mN);
    final Map<Integer, Z> parts = new TreeMap<>();
    for (final Z p : factors.toZArray()) {
      for (int e = factors.getExponent(p); e != 0; e &= e - 1) {
        // The k-th bit says whether p occurs in the squarefree factor for prime(k).
        parts.merge(Integer.numberOfTrailingZeros(e) + 1, p, Z::multiply);
      }
    }
    Z result = Z.ONE;
    for (final Map.Entry<Integer, Z> entry : parts.entrySet()) {
      result = result.multiply(Functions.PRIME.z(entry.getKey()).pow(mRank.a(entry.getValue().longValueExact())));
    }
    return result;
  }
}
