package irvine.oeis.a380;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A380528 Smallest prime p such that p^p is a divisor of A380459(n), or 1 if no such factor exists, where A380459(n) = Product_{d|n} A276086(n/d)^A349394(d).
 * @author Gregory Morse
 */
public class A380528 extends SimpleTransformSequence {

  private static final Fast PRIME = new Fast();

  private static Z leastPrime(final Z n) {
    // A349394 vanishes except at prime powers p^i, where it is p^(i-1).
    final FactorSequence fs = Jaguar.factor(n);
    final TreeMap<Long, Z> exponents = new TreeMap<>();
    for (final Z p : fs.toZArray()) {
      Z weight = Z.ONE;
      Z m = n;
      for (int i = 0; i < fs.getExponent(p); ++i) {
        m = m.divide(p);
        Z k = m;
        for (long q = 2; !k.isZero(); q = PRIME.nextPrime(q)) {
          exponents.merge(q, weight.multiply(k.mod(q)), Z::add);
          k = k.divide(q);
        }
        weight = weight.multiply(p);
      }
    }
    for (final Map.Entry<Long, Z> e : exponents.entrySet()) {
      if (e.getValue().compareTo(e.getKey()) >= 0) {
        return Z.valueOf(e.getKey());
      }
    }
    return Z.ONE;
  }

  protected A380528(final Sequence seq) {
    super(1, seq, A380528::leastPrime);
  }

  /** Construct the sequence. */
  public A380528() {
    this(new A000027());
  }
}
