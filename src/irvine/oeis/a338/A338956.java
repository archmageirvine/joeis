package irvine.oeis.a338;

import irvine.oeis.transform.ExactPaletteColorings;

/**
 * A338956 Number of oriented colorings of the 96 edges (or triangular faces) of the 4-D 24-cell using exactly n colors.
 * @author Gregory Morse
 */
public class A338956 extends ExactPaletteColorings {
  /** Construct the sequence. */
  public A338956() {
    super(1, new A338952(), 96, false);
  }
}
