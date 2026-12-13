package irvine.math.zi;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Lattice point counts in circular disks.
 * @author Gregory Morse
 */
public final class GaussianLatticePoints {

  private GaussianLatticePoints() { }

  /**
   * Count lattice points of norm at most a given bound.
   * @param bound squared radius
   * @return number of lattice points, including the origin
   */
  public static Z inDisk(final long bound) {
    if (bound < 0) {
      return Z.ZERO;
    }
    final long radius = Functions.SQRT.l(bound);
    long y = radius;
    long quadrant = radius;
    for (long x = 1; x <= radius; ++x) {
      final long max = bound - x * x;
      while (y * y > max) {
        --y;
      }
      quadrant += y;
    }
    return Z.valueOf(quadrant).multiply(4).add(1);
  }

  private static Z coprime(final Z[] primes, final int k, final long bound) {
    if (k == primes.length) {
      return inDisk(bound);
    }
    final long p = primes[k].longValueExact();
    final Z all = coprime(primes, k + 1, bound);
    if (p == 2) {
      return all.subtract(coprime(primes, k + 1, bound / 2));
    }
    final Z both = coprime(primes, k + 1, bound / p / p);
    return (p & 3) == 3 ? all.subtract(both)
      : all.subtract(coprime(primes, k + 1, bound / p).multiply2()).add(both);
  }

  /**
   * Count Gaussian integers strictly inside a disk and coprime to its radius.
   * @param n positive integer radius
   * @return number of coprime lattice points
   */
  public static Z coprime(final long n) {
    return coprime(Jaguar.factor(n).toZArray(), 0, Math.multiplyExact(n, n) - 1);
  }
}
