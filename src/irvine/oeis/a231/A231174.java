package irvine.oeis.a231;

import irvine.math.z.Z;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A231174 Integer areas of integer-sided triangles such that the distance between the incenter and the circumcenter is an integer.
 * @author Gregory Morse
 */
public class A231174 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A231174() {
    super((a, b, c, s, area) -> {
      final Z abc = Z.valueOf(a).multiply(b).multiply(c);
      final Z[] qr = abc.multiply(abc.multiply(s).subtract(Z.valueOf(area).square().multiply(8)))
        .divideAndRemainder(Z.valueOf(area).square().multiply(16 * s));
      return qr[1].isZero() && qr[0].isSquare();
    });
  }
}
