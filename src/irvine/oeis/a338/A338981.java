package irvine.oeis.a338;

import irvine.oeis.transform.ExactPaletteColorings;

/**
 * A338981 Number of unoriented colorings of the 120 dodecahedral facets of the 4-D 120-cell (or 120 vertices of the 4-D 600-cell) using exactly n colors.
 * @author Gregory Morse
 */
public class A338981 extends ExactPaletteColorings {
  /** Construct the sequence. */
  public A338981() {
    super(0, new A338965(), 120, true);
  }
}
