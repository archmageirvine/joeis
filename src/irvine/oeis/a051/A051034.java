package irvine.oeis.a051;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence2;

/**
 * A051034 Minimum number of primes needed to sum to n.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A051034 extends Sequence2 implements DirectSequence {

  private static final long[] BASES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37};
  // Least strong pseudoprime to the first twelve prime bases (Sorenson and Webster).
  private static final Z PSEUDOPRIME = new Z("318665857834031151167461");
  private Z mN = Z.ONE;

  private static boolean isPrime(final Z n) {
    if (n.bitLength() <= 61 || n.isEven()) {
      return n.isPrime();
    }
    for (final long base : BASES) {
      if (!Predicates.STRONG_PSEUDOPRIME.is(base, n)) {
        return false;
      }
    }
    if (n.compareTo(PSEUDOPRIME) < 0) {
      return true;
    }
    final Z limit = n.sqrt();
    for (Z d = Z.valueOf(41); d.compareTo(limit) <= 0; d = d.add(2)) {
      if (n.mod(d).isZero()) {
        return false;
      }
    }
    return true;
  }

  private boolean primePair(final Z n) {
    if (Z.FOUR.equals(n)) {
      return true;
    }
    final Z limit = n.divide2();
    for (Z p = Z.THREE; p.compareTo(limit) <= 0; p = p.add(2)) {
      if (isPrime(p) && isPrime(n.subtract(p))) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z a(final Z n) {
    if (isPrime(n)) {
      return Z.ONE;
    }
    if (n.isOdd()) {
      // Ternary Goldbach (Helfgott, arXiv:1312.7748).
      return isPrime(n.subtract(2)) ? Z.TWO : Z.THREE;
    }
    if (primePair(n)) {
      return Z.TWO;
    }
    // Three primes can sum to an even number only if one is 2.
    // Four always suffice: 3 plus a ternary Goldbach representation.
    return primePair(n.subtract(2)) ? Z.THREE : Z.FOUR;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
