package irvine.oeis.a349;

import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A349929 Numbers k such that A349509(k) = 3.
 * @author Gregory Morse
 */
public class A349929 extends Sequence1 {

  private static final int MODULUS = 531441; // 3^12
  private static final long MODULUS_SQUARED = (long) MODULUS * MODULUS;
  private static final int[] RESIDUES = IntStream.range(0, MODULUS / 3)
    .map(r -> 3 * r).filter(A349929::allowedResidue).toArray();
  private int mPosition = -1;
  private long mBase = 0;

  private static boolean carryless(long a, long b) {
    while (a != 0 && b != 0) {
      if (a % 3 + b % 3 >= 3) {
        return false;
      }
      a /= 3;
      b /= 3;
    }
    return true;
  }

  private static boolean allowedResidue(final int r) {
    final long n = r;
    return carryless(n * n * n % MODULUS, (6 * n * (n - 1) + 3) % MODULUS);
  }

  private static boolean completes(final long n, final long lo) {
    if (n <= 1000000000L) {
      // These bounds keep both the quadratic and the cubic's high chunks in long range.
      final long hi = n / MODULUS;
      final long middle = lo * lo * lo / MODULUS + 3 * lo * lo * hi;
      final long q = 6 * n * (n - 1) + 3;
      return carryless(middle % MODULUS, q / MODULUS % MODULUS)
        && carryless(middle / MODULUS + 3 * lo * hi * hi + MODULUS * hi * hi * hi,
          q / MODULUS_SQUARED);
    }
    final Z nz = Z.valueOf(n);
    Z a = nz.pow(3).divide(MODULUS);
    Z b = nz.multiply(n - 1).multiply(6).add(3).divide(MODULUS);
    while (!a.isZero() && !b.isZero()) {
      if (!carryless(a.mod(MODULUS), b.mod(MODULUS))) {
        return false;
      }
      a = a.divide(MODULUS);
      b = b.divide(MODULUS);
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      if (++mPosition == RESIDUES.length) {
        mPosition = 0;
        mBase = Math.addExact(mBase, MODULUS);
      }
      final int low = RESIDUES[mPosition];
      final long n = Math.addExact(mBase, low);
      // A349509 is 3 exactly when adding n^3 and 6*n*(n-1)+3 is carryless in base 3.
      if (n != 0 && completes(n, low)) {
        return Z.valueOf(n);
      }
    }
  }
}
