package irvine.oeis.a258;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A258020 Number of steps to reach a fixed point with map x -&gt; floor(tan(x)) when starting the iteration with the initial value x = n.
 * @author Gregory Morse
 */
public class A258020 extends LambdaSequence {

  /**
   * Iterate the floor of the tangent once.
   * @param n argument in radians
   * @return floor of tan(n)
   */
  public static Z step(final Z n) {
    if (n.bitLength() < 53) {
      final double t = Math.tan(n.longValue());
      final double f = Math.floor(t);
      // Use the fast result only when the one-ulp error cannot change the floor.
      if (t - f > Math.ulp(t) && f + 1 - t > Math.ulp(t)) {
        return Z.valueOf((long) f);
      }
    }
    return CR.valueOf(n).tan().floor();
  }

  /** Construct the sequence. */
  public A258020() {
    super(0, n -> {
      Z k = Z.valueOf(n);
      long count = 0;
      while (true) {
        final Z next = step(k);
        if (next.equals(k)) {
          return Z.valueOf(count);
        }
        k = next;
        ++count;
      }
    });
  }
}
