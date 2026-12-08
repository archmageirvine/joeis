package irvine.oeis.a279;

import irvine.oeis.gf.ImplicitIntegerSeries;

/**
 * A279572 Number of length n inversion sequences avoiding the patterns 120, 201, and 210.
 * @author Gregory Morse
 */
public class A279572 extends ImplicitIntegerSeries {

  /** Construct the sequence. */
  public A279572() {
    // Substitute F = 1 + x + x*u in the published polynomial, then divide by x^3.
    super(new long[][] {
      {0, -2, -2, -11, -29, -22, -5},
      {1, -4, 0, -10, -101, -108, -30},
      {1, -1, -2, 30, -115, -210, -75},
      {-1, 2, -11, 40, -30, -200, -100},
      {0, 1, -6, 5, 25, -90, -75},
      {0, 0, 1, -6, 11, -12, -30},
      {0, 0, 0, 0, -1, 2, -5}
    }, 1, 1);
  }
}
