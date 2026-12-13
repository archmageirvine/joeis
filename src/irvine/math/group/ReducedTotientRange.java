package irvine.math.group;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Range tests for two multiplicative functions associated with unit groups.
 * @author Gregory Morse
 */
public final class ReducedTotientRange {

  private static final Fast PRIME = new Fast();

  private ReducedTotientRange() {
  }

  /**
   * Test membership in the range of Carmichael's reduced totient.
   * @param n positive candidate exponent
   * @return whether a unit group has exponent n
   */
  public static boolean contains(final Z n) {
    if (n.isOdd()) {
      return n.isOne();
    }
    final FactorSequence fs = Jaguar.factor(n);
    Z lcm = Z.ONE.shiftLeft(fs.getExponent(Z.TWO));
    for (final Z d : fs.divisors()) {
      final Z p = d.add(1);
      if (p.isOdd() && PRIME.isPrime(p)) {
        lcm = lcm.lcm(d.multiply(p.pow(fs.getExponent(p))));
        if (lcm.equals(n)) {
          return true;
        }
      }
    }
    return lcm.equals(n);
  }

  private static boolean squareCount(final Z n, final List<Z> primes, final int start) {
    if (n.bitCount() == 1) {
      return true;
    }
    for (int k = start; k < primes.size(); ++k) {
      final Z p = primes.get(k);
      Z part = p.subtract(1).divide2();
      if (part.isOne()) {
        part = p;
      }
      while (n.mod(part).isZero()) {
        if (squareCount(n.divide(part), primes, k + 1)) {
          return true;
        }
        part = part.multiply(p);
      }
    }
    return false;
  }

  /**
   * Test membership in the range of the number of squares in a unit group.
   * @param n positive candidate count
   * @return whether some modulus has this many coprime squares
   */
  public static boolean containsSquareCount(final Z n) {
    return squareCount(n, squarePrimes(n), 0);
  }

  private static List<Z> squarePrimes(final Z n) {
    final List<Z> primes = new ArrayList<>();
    for (final Z d : Jaguar.factor(n).divisors()) {
      final Z p = d.multiply2().add(1);
      if (PRIME.isPrime(p)) {
        primes.add(p);
      }
    }
    return primes;
  }

  private static void collectSquares(final Z remaining, final Z product,
                                     final Z previousOrder, final List<Z> primes,
                                     final int start, final boolean cyclic,
                                     final TreeSet<Z> preimages) {
    if (remaining.bitCount() == 1 && (!cyclic || remaining.gcd(previousOrder).isOne())) {
      if (remaining.isOne()) {
        for (int e = 0; e <= 3; ++e) {
          preimages.add(product.shiftLeft(e));
        }
      } else {
        preimages.add(product.multiply(remaining).shiftLeft(3));
      }
    }
    for (int k = start; k < primes.size(); ++k) {
      final Z p = primes.get(k);
      Z part = p.subtract(1).divide2();
      Z modulus = p;
      while (remaining.mod(part).isZero() && (!cyclic || part.gcd(previousOrder).isOne())) {
        collectSquares(remaining.divide(part), product.multiply(modulus),
          previousOrder.multiply(part), primes, k + 1, cyclic, preimages);
        part = part.multiply(p);
        modulus = modulus.multiply(p);
      }
    }
  }

  /**
   * Find all moduli for a specified number of coprime squares.
   * @param n positive group order
   * @param cyclic require the subgroup of squares to be cyclic
   * @return moduli in increasing order
   */
  public static TreeSet<Z> squareCountPreimages(final Z n, final boolean cyclic) {
    final TreeSet<Z> preimages = new TreeSet<>();
    collectSquares(n, Z.ONE, Z.ONE, squarePrimes(n), 0, cyclic, preimages);
    return preimages;
  }
}
