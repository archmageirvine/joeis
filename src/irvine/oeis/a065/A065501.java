package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A065501 Number of conjugacy classes in the group SL(2,Z_n) (see A000056).
 * @author Gregory Morse
 */
public class A065501 extends MultiplicativeSequence {

  // A nonscalar matrix is t I + p^j B with j maximal. Modulo p^(e-j),
  // B is cyclic, so trace s and determinant d specify its GL class.
  // Its SL splitting factor is the index of the unit values of
  // det(x I + y B) = x^2 + s x y + d y^2, which include all unit squares.
  private static int index(final int s, final int d, final int mod) {
    int units = 0;
    for (int x = 0; x < mod; ++x) {
      for (int y = 0; y < mod; ++y) {
        final int norm = (x * x + s * x * y + d * y * y) & (mod - 1);
        if ((norm & 1) != 0) {
          units |= 1 << norm;
        }
      }
    }
    return (mod / 2) / Integer.bitCount(units);
  }

  private static Z twoPower(final int e) {
    // Scalar matrices correspond to square roots of unity.
    Z total = Z.ONE.shiftLeft(Math.min(e - 1, 2));
    for (int j = 0; j < e; ++j) {
      // Odd square classes are determined modulo 8.
      final int bits = Math.min(e - j, 3);
      final int mod = 1 << bits;
      int count = 0;
      if (j == 0) {
        for (int s = 0; s < mod; ++s) {
          count += index(s, 1, mod);
        }
      } else {
        // For each t with t^2 = 1 mod 2^j and each d, the determinant
        // condition fixes s. Every odd t is its own inverse mod 8.
        final Z step = Z.ONE.shiftLeft(j);
        for (int k = 0; k < (1 << Math.min(j - 1, 2)); ++k) {
          final Z t = step.divide2().multiply(k / 2).add((k & 1) == 0 ? 1 : -1);
          final Z c = Z.ONE.subtract(t.square()).shiftRight(j);
          for (int d = 0; d < mod; ++d) {
            final int s = t.multiply(c.subtract(step.multiply(d))).mod(Z.valueOf(mod)).intValueExact();
            count += index(s, d, mod);
          }
        }
      }
      total = total.add(Z.valueOf(count).shiftLeft(e - j - bits));
    }
    return total;
  }

  private static Z classes(final Z p, final int e) {
    if (p.isEven()) {
      return twoPower(e);
    }
    // Odd p: splitting factor 2 exactly when s^2 = 4d mod p, else 1.
    // For j=0, d=1 and two traces mod p split. For 0<j<e,
    // t = +/-1, each d fixes s, and one d mod p splits.
    final Z q = p.pow(e - 1);
    return p.add(2).multiply(q).add(p.add(1).multiply2().multiply(q.subtract(1)).divide(p.subtract(1))).add(2);
  }

  /** Construct the sequence. */
  public A065501() {
    super(1, A065501::classes);
  }
}
