package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.TrianglePerimeterSum;

/**
 * A308091 Sum of the areas of the integer-sided triangles with perimeter n and integer area.
 * @author Gregory Morse
 */
public class A308091 extends TrianglePerimeterSum {

  @Override
  protected Z weight(final long a, final long b, final long c) {
    final Z h = Z.valueOf(a + b + c).multiply(b + c - a).multiply(a + c - b).multiply(a + b - c);
    final Z[] sr = h.sqrtAndRemainder();
    return sr[1].isZero() ? sr[0].divide(4) : Z.ZERO;
  }
}
