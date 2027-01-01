package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A210207 Area A of the non-right triangles such that A, the sides, and the circumradius are integers.
 * @author Gregory Morse
 */
public class A210207 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A210207() {
    super((a, b, c, s, area) -> a * a + b * b != c * c && Z.valueOf(a).multiply(b).multiply(c).mod(4 * area) == 0);
  }
}
