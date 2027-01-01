package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A181925 Area A of the triangles such that A, the sides, and at least one of the three bisectors are integers.
 * @author Gregory Morse
 */
public class A181925 extends FilteredHeronianAreas {

  private static boolean bisector(final long a, final long b, final long c, final long s) {
    final Z[] qr = Z.valueOf(b).multiply(c).multiply(4 * s).multiply(s - a).divideAndRemainder(Z.valueOf(b + c).square());
    return qr[1].isZero() && qr[0].isSquare();
  }

  /** Construct the sequence. */
  public A181925() {
    super((a, b, c, s, area) -> bisector(a, b, c, s) || bisector(b, c, a, s) || bisector(c, a, b, s));
  }
}
