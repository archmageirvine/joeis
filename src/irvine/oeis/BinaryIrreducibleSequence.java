package irvine.oeis;

import java.util.BitSet;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a014.A014580;

/**
 * Enumerate binary irreducible polynomials using a degree-local sieve.
 * @author Gregory Morse
 */
final class BinaryIrreducibleSequence extends Sequence1 {

  // Bound the degree-local bit set to eight MiB. Higher degrees use the general test.
  private static final int SIEVE_DEGREE = 26;
  private int mDegree = 1;
  private int mCode = 1;
  private BitSet mReducible;
  private Z mLarge;

  private static BitSet reducibles(final int degree) {
    final int size = 1 << degree;
    final BitSet marked = new BitSet(size);
    final A014580 factors = new A014580();
    factors.skip(2); // The caller already excludes multiples of x and x+1.
    for (Z factor = factors.next(); 2 * (factor.bitLength() - 1) <= degree; factor = factors.next()) {
      final int p = factor.intValueExact();
      final int qDegree = degree - factor.bitLength() + 1;
      // The cofactor has leading and constant coefficients 1 and odd weight.
      // Enumerate its other bits in Gray order, toggling bit 1 to preserve parity.
      int product = ((p << qDegree) ^ (p << 1) ^ p) & (size - 1);
      marked.set(product);
      for (int k = 1; k < 1 << (qDegree - 2); ++k) {
        product ^= (p << 1) ^ (p << (2 + Integer.numberOfTrailingZeros(k)));
        marked.set(product);
      }
    }
    return marked;
  }

  @Override
  public Z next() {
    if (mLarge == null) {
      while (true) {
        if (++mCode == 2 << mDegree) {
          if (++mDegree > SIEVE_DEGREE) {
            mLarge = Z.valueOf(mCode - 1L);
            break;
          }
          mReducible = reducibles(mDegree);
        }
        // Every reducible passing these tests has an irreducible factor of degree at most d/2.
        if (mDegree == 1 || ((mCode & 1) != 0 && (Integer.bitCount(mCode) & 1) != 0
          && !mReducible.get(mCode - (1 << mDegree)))) {
          return Z.valueOf(mCode);
        }
      }
    }
    do {
      mLarge = mLarge.add(2);
    } while (!BinaryPolynomial.isIrreducible(mLarge));
    return mLarge;
  }
}
