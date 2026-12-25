package irvine.oeis.a338;

import irvine.oeis.transform.ExactPaletteColorings;

/**
 * A338982 Number of chiral pairs of colorings of the 120 dodecahedral facets of the 4-D 120-cell (or 120 vertices of the 4-D 600-cell) using exactly n colors.
 * @author Gregory Morse
 */
public class A338982 extends ExactPaletteColorings {
  /** Construct the sequence. */
  public A338982() {
    super(0, new A338966(), 120, true);
  }
}
