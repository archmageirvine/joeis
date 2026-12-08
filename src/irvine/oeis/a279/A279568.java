package irvine.oeis.a279;

import irvine.oeis.gf.ImplicitIntegerSeries;

/**
 * A279568 Number of length n inversion sequences avoiding the patterns 110, 120, 201, and 210.
 * @author Gregory Morse
 */
public class A279568 extends ImplicitIntegerSeries {

  /** Construct the sequence. */
  public A279568() {
    // Substitute F = 1 + x + x*u in the published polynomial, then divide by x^3.
    super(new long[][] {
      {0, 2, 8, 24, 30, 16, 3},
      {-1, -1, 2, 59, 116, 80, 18},
      {0, 0, -18, 36, 165, 160, 45},
      {0, 3, -11, -6, 100, 160, 60},
      {0, 0, 0, -4, 20, 80, 45},
      {0, 0, -1, 3, 0, 16, 18},
      {0, 0, 0, 0, 1, 0, 3}
    }, 1, 1);
  }
}
