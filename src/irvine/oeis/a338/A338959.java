package irvine.oeis.a338;

import irvine.oeis.transform.ExactPaletteColorings;

/**
 * A338959 Number of achiral colorings of the 96 edges (or triangular faces) of the 4-D 24-cell using exactly n colors.
 * @author Gregory Morse
 */
public class A338959 extends ExactPaletteColorings {
  /** Construct the sequence. */
  public A338959() {
    super(1, new A338955(), 60, true);
  }
}
