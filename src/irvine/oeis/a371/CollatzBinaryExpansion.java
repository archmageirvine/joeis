package irvine.oeis.a371;

import irvine.math.z.Z;

/**
 * An odd Collatz trajectory followed by an alternating binary suffix.
 * @author Gregory Morse
 */
public final class CollatzBinaryExpansion {

  private Z mOdd;
  private Z mBits = Z.ZERO;

  /**
   * Start an iteration from an odd positive integer.
   * @param odd initial term
   */
  public CollatzBinaryExpansion(final Z odd) {
    if (odd.signum() <= 0 || !odd.isOdd()) {
      throw new IllegalArgumentException();
    }
    mOdd = odd;
  }

  /**
   * Replace each trailing binary zero of a positive integer by 01.
   * @param n positive integer
   * @return expanded integer
   */
  public static Z stretch(final Z n) {
    final int zeros = n.getLowestSetBit();
    if (zeros < 0 || n.signum() < 0) {
      throw new IllegalArgumentException();
    }
    return n.shiftLeft(zeros).add(Z.ONE.shiftLeft(Math.multiplyExact(2, zeros)).subtract(1).divide(3));
  }

  /**
   * Odd part of 3*n+1.
   * @param n nonnegative integer
   * @return reduced Collatz step
   */
  public static Z reduce(final Z n) {
    final Z m = n.multiply(3).add(1);
    return m.shiftRight(m.getLowestSetBit());
  }

  /**
   * Count odd preimages under the map n to stretch(3*n+1).
   * @param n proposed image
   * @return number of odd preimages
   */
  public static int oddPreimages(final long n) {
    int count = 0;
    if (n <= (Long.MAX_VALUE - 1) / 3) {
      long h = 3 * n + 1;
      for (int e = 1; (h & 7) == 0; ++e) {
        h >>>= 2;
        // (h-1)/3 must be odd, and 2^e times it must be 1 mod 3.
        if (h % 9 == ((e & 1) == 0 ? 4 : 7)) {
          ++count;
        }
      }
    } else {
      Z h = Z.valueOf(n).multiply(3).add(1);
      for (int e = 1; h.mod(8) == 0; ++e) {
        h = h.shiftRight(2);
        if (h.mod(9) == ((e & 1) == 0 ? 4 : 7)) {
          ++count;
        }
      }
    }
    return count;
  }

  /**
   * Odd part orbit corresponding to the current expanded term.
   * @return current reduced-orbit term
   */
  public Z odd() {
    return mOdd;
  }

  /**
   * Valuation of 3*n+1 for the current expanded term n.
   * @return valuation
   */
  public Z valuation() {
    return mBits.add(mOdd.multiply(3).add(1).getLowestSetBit());
  }

  /** Advance the expanded orbit and the reduced orbit together. */
  public void advance() {
    final Z m = mOdd.multiply(3).add(1);
    final int e = m.getLowestSetBit();
    // 3*x+1 = (3*u+1)*2^b. One step replaces b by 2*(b+e)
    // and advances the odd prefix u to (3*u+1)/2^e.
    mOdd = m.shiftRight(e);
    mBits = mBits.add(e).multiply2();
  }

  /**
   * Recover the current expanded term.
   * @return term including its alternating suffix
   */
  public Z value() {
    final int shift = mBits.intValueExact();
    return mOdd.shiftLeft(shift).add(Z.ONE.shiftLeft(shift).subtract(1).divide(3));
  }

  /**
   * Floor of the binary logarithm of the expanded term.
   * @return number of bits excluding the leading bit
   */
  public Z log2() {
    return mBits.add(mOdd.bitLength() - 1L);
  }

  /**
   * The term of A086893 with the specified bit length.
   * @param bits positive bit length
   * @return Stern index with that length
   */
  public static Z stern(final int bits) {
    if (bits < 1) {
      return Z.ZERO;
    }
    return ((bits & 1) == 0 ? Z.FIVE.shiftLeft(bits - 1) : Z.ONE.shiftLeft(bits + 1)).subtract(1).divide(3);
  }

  private static Z sternRank(final Z n, final boolean inclusive) {
    final int length = n.bitLength();
    if (length == 0) {
      return Z.ZERO;
    }
    final int comparison = n.compareTo(stern(length));
    return Z.valueOf(comparison > 0 || inclusive && comparison == 0 ? length : length - 1L);
  }

  /**
   * Count A086893 terms from n to stretch(3*n+1), inclusive.
   * @param n lower endpoint
   * @return count in the interval
   */
  public static Z interval(final Z n) {
    return sternRank(stretch(n.multiply(3).add(1)), true).subtract(sternRank(n, false));
  }

  /**
   * Count A086893 terms between the current and next expanded steps and advance.
   * @return count in the closed interval
   */
  public Z intervalAndAdvance() {
    // A086893 has one term of each length, and its length-b term
    // extends by the same alternating suffix when the length increases by 2.
    final Z lower = mBits.add(sternRank(mOdd, false));
    advance();
    return mBits.add(sternRank(mOdd, true)).subtract(lower);
  }

  private Z scale(final Z n) {
    return n.isZero() ? Z.ZERO : n.shiftLeft(mBits.intValueExact());
  }

  /**
   * Difference from the Stern index of the same bit length.
   * @return signed difference
   */
  public Z difference() {
    return scale(mOdd.subtract(stern(mOdd.bitLength())));
  }

  /**
   * Difference from the greatest Stern index not exceeding the term.
   * @return nonnegative difference
   */
  public Z floorDifference() {
    final int bits = mOdd.bitLength();
    final Z s = stern(bits);
    return scale(mOdd.subtract(s.compareTo(mOdd) <= 0 ? s : stern(bits - 1)));
  }

  /**
   * XOR with the Stern index of the same bit length.
   * @return XOR
   */
  public Z xor() {
    return scale(mOdd.xor(stern(mOdd.bitLength())));
  }

  /**
   * Weight of the XOR with the Stern index of the same bit length.
   * @return binary weight
   */
  public Z xorWeight() {
    return Z.valueOf(mOdd.xor(stern(mOdd.bitLength())).bitCount());
  }
}
