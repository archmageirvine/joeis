package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A402785 Numbers k such that there exist positive integers x, y, z with x+y+z = rad(x*y*z) = k.
 * @author Sean A. Irvine
 */
public class A402785 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402785() {
    super(1, k -> {
      for (long x = 1; 3 * x <= k; ++x) {
        for (long y = x; 2 * y <= k - x; ++y) {
          final long z = k - x - y;
          if (Functions.RAD.z(Z.valueOf(x).multiply(y).multiply(z)).equals(k)) {
            return true;
          }
        }
      }
      return false;
    });
  }
}
