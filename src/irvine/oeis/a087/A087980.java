package irvine.oeis.a087;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087980 Numbers whose prime factors are consecutive primes starting from 2 and with strictly decreasing prime exponents.
 * @author Sean A. Irvine
 */
public class A087980 extends Sequence1 {

  private final TreeMap<Z, FactorSequence> mA = new TreeMap<>();
  {
    mA.put(Z.ONE, new FactorSequence());
  }

  @Override
  public Z next() {
    final Map.Entry<Z, FactorSequence> e = mA.pollFirstEntry();
    final Z n = e.getKey();
    final FactorSequence fs = e.getValue();
    // Multiply by 2
    final FactorSequence fs2 = new FactorSequence(fs);
    fs2.add(Z.TWO, FactorSequence.PRIME);
    mA.put(n.multiply2(), fs2);
    // Increase any other possible factor
    final Z[] p = fs.toZArray();
    for (int k = 1; k < p.length; ++k) {
      final int ek = fs.getExponent(p[k]);
      if (ek + 1 < fs.getExponent(p[k - 1])) {
        final FactorSequence fsk = new FactorSequence(fs);
        fsk.add(p[k], FactorSequence.PRIME);
        mA.put(n.multiply(p[k]), fsk);
      }
    }
    // Include a new prime
    if (p.length > 0 && fs.getExponent(p[p.length - 1]) > 1) {
      final Z q = Functions.NEXT_PRIME.z(p[p.length - 1]);
      fs.add(q, FactorSequence.PRIME);
      mA.put(n.multiply(q), fs);
    }
    return n;
  }
}

