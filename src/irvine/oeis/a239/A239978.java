package irvine.oeis.a239;

import irvine.oeis.FilteredHeronianAreas;

/**
 * A239978 Areas of indecomposable primitive integer Heronian triangles (including primitive Pythagorean triangles), in increasing order.
 * @author Gregory Morse
 */
public class A239978 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A239978() {
    super(true, (a, b, c, s, area) -> a * a + b * b == c * c
      || (2 * area % a != 0 && 2 * area % b != 0 && 2 * area % c != 0));
  }
}
