package irvine.oeis.a338;

import irvine.oeis.transform.ExactPaletteColorings;

/**
 * A338980 Number of oriented colorings of the 120 dodecahedral facets of the 4-D 120-cell (or 120 vertices of the 4-D 600-cell) using exactly n colors.
 * @author Gregory Morse
 */
public class A338980 extends ExactPaletteColorings {
  /** Construct the sequence. */
  public A338980() {
    super(0, new A338964(), 120, true);
  }
}
