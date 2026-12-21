package irvine.oeis.a373;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A373982 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A278226(A328768(i)) = A278226(A328768(j)), for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A373982 extends Sequence0 {

  private final Map<List<Z>, Z> mLabels = new HashMap<>();
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    // In A328768 each prime p contributes e*n/p times the product of primes below p.
    final TreeMap<Z, Z> coeffs = new TreeMap<>();
    if (mN > 1) {
      final FactorSequence fs = Jaguar.factor(mN);
      for (final Z p : fs.toZArray()) {
        coeffs.put(p, Z.valueOf(mN).divide(p).multiply(fs.getExponent(p)));
      }
    }
    // Carry in prime radices. A278226 depends only on the multiset of nonzero digits.
    final List<Z> digits = new ArrayList<>();
    while (!coeffs.isEmpty()) {
      final Map.Entry<Z, Z> entry = coeffs.pollFirstEntry();
      final Z p = entry.getKey();
      final Z[] qr = entry.getValue().divideAndRemainder(p);
      if (!qr[1].isZero()) {
        digits.add(qr[1]);
      }
      if (!qr[0].isZero()) {
        coeffs.merge(Functions.NEXT_PRIME.z(p), qr[0], Z::add);
      }
    }
    Collections.sort(digits);
    return mLabels.computeIfAbsent(digits, k -> Z.valueOf(mLabels.size() + 1));
  }
}
