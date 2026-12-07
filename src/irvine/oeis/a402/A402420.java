package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A402420 Integers w such that the Diophantine equation x^2 + y^3 + z^4 = w^5 with x,y,z,w pairwise distinct has no positive integer solutions.
 * @author Sean A. Irvine
 */
public class A402420 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402420() {
    super(1, w -> {
      final Z w5 = Z.valueOf(w).pow(5);
      Z z4;
      for (long z = 1; (z4 = Z.valueOf(z).pow(4)).compareTo(w5) < 0; ++z) {
        if (z != w) {
          final Z rz = w5.subtract(z4);
          Z y3;
          for (long y = 1; (y3 = Z.valueOf(y).pow(3)).compareTo(rz) < 0; ++y) {
            if (y != z && y != w) {
              final Z ry = rz.subtract(y3);
              final Z[] x = ry.sqrtAndRemainder();
              if (x[1].isZero() && !x[0].equals(y) && !x[0].equals(z) && !x[0].equals(w)) {
                return false;
              }
            }
          }
        }
      }
      return true;
    });
  }
}
