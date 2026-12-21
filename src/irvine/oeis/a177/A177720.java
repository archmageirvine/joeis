package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A177720 Number of line segments connecting exactly 4 points in an n x n grid of points.
 * @author Gregory Morse
 */
public class A177720 extends LambdaSequence {

  protected A177720(final int points) {
    super(1, n -> segments(Math.toIntExact(n), points - 1));
  }

  /** Construct the sequence. */
  public A177720() {
    this(4);
  }

  private static Z segments(final int n, final int steps) {
    if (n <= steps) {
      return Z.ZERO;
    }
    final int max = (n - 1) / steps;
    // The two axis directions, plus pairs of slopes of opposite sign.
    return Integers.SINGLETON.sum(1, max, dx -> Integers.SINGLETON.sum(1, max,
      dy -> Functions.GCD.i(dx, dy) == 1 ? Z.valueOf(n - (long) steps * dx).multiply(n - (long) steps * dy) : Z.ZERO))
      .add((long) n * (n - steps)).multiply2();
  }
}
