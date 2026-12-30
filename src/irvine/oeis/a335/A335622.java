package irvine.oeis.a335;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.TrianglePerimeterSum;

/**
 * A335622 Number of integer-sided triangles with perimeter n such that the average of each pair of side lengths is prime.
 * @author Gregory Morse
 */
public class A335622 extends TrianglePerimeterSum {

  @Override
  protected Z weight(final long a, final long b, final long c) {
    return ((a ^ b | b ^ c) & 1) == 0 && Predicates.PRIME.is((a + b) / 2)
      && Predicates.PRIME.is((a + c) / 2) && Predicates.PRIME.is((b + c) / 2) ? Z.ONE : Z.ZERO;
  }
}
