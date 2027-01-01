package irvine.oeis.a208;

import irvine.math.z.Z;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A208984 Areas A of the triangles such that A, the sides, the circumradius and the inradius are integers.
 * @author Gregory Morse
 */
public class A208984 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A208984() {
    super((a, b, c, s, area) -> area % s == 0 && Z.valueOf(a).multiply(b).multiply(c).mod(4 * area) == 0);
  }
}
