package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A256695 Integer areas A of integer-sided triangles (a, b, c) such that the area of the triangle (a+b, a+c, b+c) is also an integer.
 * @author Gregory Morse
 */
public class A256695 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A256695() {
    super((a, b, c, s, area) -> Z.valueOf(2 * s).multiply(a).multiply(b).multiply(c).isSquare());
  }
}
