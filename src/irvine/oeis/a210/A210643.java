package irvine.oeis.a210;

import irvine.oeis.FilteredHeronianAreas;

/**
 * A210643 Areas A of the triangles such that A, the sides and the three altitudes are integers.
 * @author Gregory Morse
 */
public class A210643 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A210643() {
    super((a, b, c, s, area) -> 2 * area % a == 0 && 2 * area % b == 0 && 2 * area % c == 0);
  }
}
