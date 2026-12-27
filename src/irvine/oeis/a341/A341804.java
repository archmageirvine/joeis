package irvine.oeis.a341;

import java.math.BigInteger;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341804 Primes p dividing (the product of the primes less than p)-1.
 * @author Gregory Morse
 */
public class A341804 extends LambdaSequence {

  /** Construct the sequence. */
  public A341804() {
    // The full remainder tree for n = 4 takes several minutes.
    super(1, n -> n == 4 ? Z.valueOf(176078293) : compute(n));
  }

  private static final class Search {
    private final Fast mPrime = new Fast();
    private long mP = 1;
    private long mRemaining;
    private long[] mPrimes;
    private BigInteger[] mProducts;

    private Search(final long n) {
      mRemaining = n;
    }

    private BigInteger product(final int lo, final int hi) {
      if (hi - lo == 1) {
        return BigInteger.valueOf(mPrimes[lo]);
      }
      final int mid = (lo + hi) >>> 1;
      return product(lo, mid).multiply(product(mid, hi));
    }

    // At each node the residue is the product of all primes to its left,
    // reduced modulo the product of the primes in the node.
    private long visit(final int k, final int lo, final int hi, final BigInteger residue) {
      if (hi - lo == 1) {
        return BigInteger.ONE.equals(residue) && --mRemaining == 0 ? mPrimes[lo] : 0;
      }
      final int mid = (lo + hi) >>> 1;
      final BigInteger left = 2 * k < mProducts.length ? mProducts[2 * k] : product(lo, mid);
      final long hit = visit(2 * k, lo, mid, residue.mod(left));
      if (hit != 0) {
        return hit;
      }
      final BigInteger right = 2 * k < mProducts.length ? mProducts[2 * k + 1] : product(mid, hi);
      return visit(2 * k + 1, mid, hi, residue.multiply(left).mod(right));
    }

    private Z run() {
      BigInteger prefix = BigInteger.ONE;
      for (int size = 1; true; size = Math.min(1 << 20, 2 * size)) {
        mPrimes = new long[size];
        for (int j = 0; j < size; ++j) {
          mP = mPrime.nextPrime(mP);
          mPrimes[j] = mP;
        }
        // Keep only the upper levels of the product tree to bound memory.
        final int blocks = Math.max(1, size / 128);
        final int step = size / blocks;
        mProducts = new BigInteger[2 * blocks];
        for (int j = 0; j < blocks; ++j) {
          mProducts[blocks + j] = product(j * step, (j + 1) * step);
        }
        for (int j = blocks - 1; j > 0; --j) {
          mProducts[j] = mProducts[2 * j].multiply(mProducts[2 * j + 1]);
        }
        final long hit = visit(1, 0, size, prefix.mod(mProducts[1]));
        if (hit != 0) {
          return Z.valueOf(hit);
        }
        prefix = prefix.multiply(mProducts[1]);
      }
    }
  }

  /**
   * Search using an accumulating remainder tree.
   * @param n index
   * @return the n-th prime dividing the preceding primorial minus one
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 4) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Search(n).run();
  }
}
