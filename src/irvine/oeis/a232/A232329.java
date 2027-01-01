package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A232329 Integer areas A of the integer-sided triangles such that the product of the inradius and the circumradius is a square.
 * @author Gregory Morse
 */
public class A232329 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A232329() {
    super((a, b, c, s, area) -> {
      final Z[] qr = Z.valueOf(a).multiply(b).multiply(c).divideAndRemainder(Z.valueOf(4 * s));
      return qr[1].isZero() && qr[0].isSquare();
    });
  }
}
