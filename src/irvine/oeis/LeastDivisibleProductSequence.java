package irvine.oeis;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Least positive witness for divisibility by a product of the witness and another value.
 * @author Gregory Morse
 */
public abstract class LeastDivisibleProductSequence extends AbstractSequence {

  private static final int MAX_BLOCK_SIZE = 1 << 16;
  private long mN = 0;
  private long mLo = 1;
  private long[] mBlock = new long[0];

  /** Construct the sequence. */
  protected LeastDivisibleProductSequence() {
    super(1);
  }

  private static void mark(final long[] primes, final int[] exponents, final int j,
                           final long d, final long lo, final long hi,
                           final long k, final long[] block) {
    if (j == primes.length) {
      if (d >= lo && block[(int) (d - lo)] == 0) {
        block[(int) (d - lo)] = k;
      }
    } else {
      long v = d;
      for (int e = 0; ; ++e) {
        mark(primes, exponents, j + 1, v, lo, hi, k, block);
        if (e == exponents[j] || v > hi / primes[j]) {
          break;
        }
        v *= primes[j];
      }
    }
  }

  private void fillBlock(final long lo, final int length) {
    final long hi = lo + (length - 1);
    final Z limit = Z.valueOf(hi);
    final long[] block = new long[length];
    for (long k = 1; ; ++k) {
      final Map<Z, Integer> powers = new TreeMap<>();
      final FactorSequence fs = Jaguar.factor(k);
      final Z[] factors = fs.toZArray();
      for (final Z p : factors) {
        powers.put(p, fs.getExponent(p));
      }
      addExponents(k, fs, factors, powers);
      powers.keySet().removeIf(p -> p.compareTo(limit) > 0);
      final long[] primes = new long[powers.size()];
      final int[] exponents = new int[powers.size()];
      int j = 0;
      for (final Map.Entry<Z, Integer> pe : powers.entrySet()) {
        primes[j] = pe.getKey().longValueExact();
        exponents[j++] = pe.getValue();
      }
      mark(primes, exponents, 0, 1, lo, hi, k, block);
      if (k == hi) {
        break;
      }
    }
    mLo = lo;
    mBlock = block;
  }

  /**
   * Add the exponents of the second factor.
   * @param k witness candidate
   * @param fs factorization of the witness
   * @param factors primes in the factorization of the witness
   * @param powers exponents of the product
   */
  protected abstract void addExponents(long k, FactorSequence fs, Z[] factors, Map<Z, Integer> powers);

  /**
   * Transform the least witness for a sequence index.
   * @param n index
   * @param k least witness
   * @return the corresponding term
   */
  protected Z term(final long n, final long k) {
    return Z.valueOf(k);
  }

  @Override
  public Z next() {
    mN = Math.incrementExact(mN);
    if (mN - mLo >= mBlock.length) {
      fillBlock(mN, (int) Math.min(Math.min(mN, MAX_BLOCK_SIZE), Long.MAX_VALUE - mN + 1));
    }
    return term(mN, mBlock[(int) (mN - mLo)]);
  }
}
