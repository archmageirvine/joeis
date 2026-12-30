package irvine.oeis.a403;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403708 Numbers k such that sigma_{-3}(k) &gt; sigma_{-3}(m) for all m &lt; k, where sigma_{-3}(k) is the sum of the inverse cubes of the divisors of k.
 * @author Gregory Morse
 */
public class A403708 extends Sequence1 {

  private final int mPower;
  private final Fast mPrime = new Fast();
  private final List<Z> mRecords = new ArrayList<>();
  private Z mLimit = Z.valueOf(256);
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param power exponent of the reciprocal divisors
   */
  protected A403708(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A403708() {
    this(3);
  }

  private void extend() {
    // Store sigma_s(m); cross multiplication compares sigma_s(m)/m^s exactly.
    final TreeMap<Z, Z> records = new TreeMap<>();
    records.put(Z.ONE, Z.ONE);
    Z primorial = Z.ONE;
    for (Z p = Z.TWO; primorial.multiply(p).compareTo(mLimit) <= 0; p = mPrime.nextPrime(p)) {
      final Z q = p.pow(mPower);
      final TreeMap<Z, Z> candidates = new TreeMap<>();
      // Removing the p-part must leave a record among numbers on the earlier primes.
      // Exponents are nonincreasing: swapping an inversion improves both comparisons.
      for (final Map.Entry<Z, Z> e : records.tailMap(primorial).entrySet()) {
        Z x = e.getKey();
        Z divisor = primorial;
        Z sigma = Z.ONE;
        while (e.getKey().mod(divisor).isZero()) {
          x = x.multiply(p);
          if (x.compareTo(mLimit) > 0) {
            break;
          }
          sigma = sigma.multiply(q).add(1);
          candidates.put(x, e.getValue().multiply(sigma));
          divisor = divisor.multiply(primorial);
        }
      }
      records.putAll(candidates);
      // Nothing below the new primorial can change.
      final Map.Entry<Z, Z> previous = records.lowerEntry(primorial.multiply(p));
      BigInteger best = previous.getValue().bigIntegerValue();
      BigInteger denominator = previous.getKey().bigIntegerValue().pow(mPower);
      final Iterator<Map.Entry<Z, Z>> it = records.tailMap(primorial.multiply(p)).entrySet().iterator();
      while (it.hasNext()) {
        final Map.Entry<Z, Z> e = it.next();
        final BigInteger d = e.getKey().bigIntegerValue().pow(mPower);
        if (e.getValue().bigIntegerValue().multiply(denominator).compareTo(best.multiply(d)) > 0) {
          best = e.getValue().bigIntegerValue();
          denominator = d;
        } else {
          it.remove();
        }
      }
      primorial = primorial.multiply(p);
    }
    mRecords.clear();
    mRecords.addAll(records.keySet());
    mLimit = mLimit.shiftLeft(Math.min(128, mLimit.bitLength() - 1));
  }

  @Override
  public Z next() {
    while (mN >= mRecords.size()) {
      extend();
    }
    return mRecords.get(mN++);
  }
}
