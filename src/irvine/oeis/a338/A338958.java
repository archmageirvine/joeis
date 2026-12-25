package irvine.oeis.a338;

import irvine.oeis.transform.ExactPaletteColorings;

/**
 * A338958 Number of chiral pairs of colorings of the 96 edges (or triangular faces) of the 4-D 24-cell using exactly n colors.
 * @author Gregory Morse
 */
public class A338958 extends ExactPaletteColorings {
  /** Construct the sequence. */
  public A338958() {
    super(2, new A338954(), 96, true);
  }
}
