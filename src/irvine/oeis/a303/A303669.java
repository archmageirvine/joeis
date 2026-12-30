package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a088.A088897;

/**
 * A303669 a(n) is the number of lattice points in a Cartesian grid between a circle of radius n, centered at the origin, and an inscribed equilateral triangle; one of the sides of triangle is perpendicular to X-axis.
 * @author Gregory Morse
 */
public class A303669 extends LambdaSequence {

  /** Construct the sequence. */
  public A303669() {
    super(1, n -> {
      final Z disk = A088897.count(Math.toIntExact(n), Math.toIntExact(n), true);
      long triangle = 0;
      for (long x = -(n / 2); x < n; ++x) {
        triangle += 2 * Functions.SQRT.l((n - x) * (n - x) / 3) + 1;
      }
      return disk.subtract(triangle);
    });
  }
}
