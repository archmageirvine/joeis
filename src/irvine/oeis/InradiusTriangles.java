package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;

/**
 * Integer triangles with specified ratio of area to perimeter.
 * @author Gregory Morse
 */
public final class InradiusTriangles {

  private InradiusTriangles() { }

  /**
   * Scaled perimeters with multiplicity.
   * @param n ratio of area to perimeter
   * @param divisor common divisor of perimeters
   * @return the ordered list
   */
  public static List<Z> perimeters(final int n, final int divisor) {
    // As in A007237, write x <= y <= z for the semiperimeter minus
    // each side. Heron's formula gives xyz = 4n^2 (x+y+z), so
    // 4n^2 < xy <= 12n^2 and z is determined by x and y.
    final long d = Math.multiplyExact(4L * n, n);
    final long limit = Math.multiplyExact(3, d);
    final List<Z> res = new ArrayList<>();
    for (long x = 1; x <= limit / x; ++x) {
      for (long y = Math.max(x, d / x + 1); y <= limit / x; ++y) {
        final long num = Math.multiplyExact(d, x + y);
        final long den = x * y - d;
        if (num / den < y) {
          break;
        }
        if (num % den == 0) {
          res.add(Z.valueOf(num / den).add(x + y).multiply2().divide(divisor));
        }
      }
    }
    Collections.sort(res);
    return res;
  }

  /**
   * Distinct areas in increasing order.
   * @param n ratio of area to perimeter
   * @return the areas
   */
  public static Set<Z> areas(final int n) {
    final Set<Z> res = new TreeSet<>();
    for (final Z p : perimeters(n, 1)) {
      res.add(p.multiply(n));
    }
    return res;
  }
}
