package irvine.oeis.a169;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A169911 Primes in carryless digital root arithmetic in base 10.
 * @author Gregory Morse
 */
public class A169911 extends Sequence1 {

  private Z mK = Z.ZERO;
  private Z mLimit = Z.ONE;
  private int mDigits = 0;
  private final Set<Z> mProducts = new HashSet<>();

  private static boolean unit(final Z n) {
    return n.compareTo(Z.TEN) < 0 && n.mod(3) != 0;
  }

  /**
   * Multiply without carries, reducing nonzero coefficients to digital roots.
   * @param a first operand
   * @param b second operand
   * @return digital-root carryless product
   */
  public static Z product(final Z a, final Z b) {
    final String s = a.toString();
    final String t = b.toString();
    final int[] c = new int[s.length() + t.length() - 1];
    for (int i = 0; i < s.length(); ++i) {
      final int x = s.charAt(i) - '0';
      for (int j = 0; j < t.length(); ++j) {
        final int y = t.charAt(j) - '0';
        final int sum = c[i + j] + x * y;
        c[i + j] = sum == 0 ? 0 : 1 + (sum - 1) % 9;
      }
    }
    final StringBuilder sb = new StringBuilder(c.length);
    for (final int digit : c) {
      sb.append(digit);
    }
    return new Z(sb);
  }

  private void markProducts() {
    mProducts.clear();
    // Positive leading coefficients cannot vanish under digital-root
    // reduction. Thus the product length is the sum of factor lengths minus one.
    for (int i = 1; i <= (mDigits + 1) / 2; ++i) {
      final int j = mDigits + 1 - i;
      final Z minA = Z.TEN.pow(i - 1);
      final Z maxA = minA.multiply(10);
      final Z minB = Z.TEN.pow(j - 1);
      final Z maxB = minB.multiply(10);
      for (Z a = minA; a.compareTo(maxA) < 0; a = a.add(1)) {
        if (!unit(a)) {
          for (Z b = i == j ? a : minB; b.compareTo(maxB) < 0; b = b.add(1)) {
            if (!unit(b)) {
              mProducts.add(product(a, b));
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    do {
      mK = mK.add(1);
      if (mK.equals(mLimit)) {
        mLimit = mLimit.multiply(10);
        ++mDigits;
        markProducts();
      }
    } while (unit(mK) || mProducts.contains(mK));
    return mK;
  }
}
