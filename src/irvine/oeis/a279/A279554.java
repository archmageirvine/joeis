package irvine.oeis.a279;

import irvine.oeis.gf.ImplicitIntegerSeries;

/**
 * A279554 Number of length n inversion sequences avoiding the patterns 010, 101, 120, 201, and 210.
 * @author Gregory Morse
 */
public class A279554 extends ImplicitIntegerSeries {

  /** Construct the sequence. */
  public A279554() {
    // Substitute F = 1 + x + x*u in the published polynomial, then divide by x^3.
    super(new long[][] {
      {0, 2, 15, 16, 4},
      {-1, -11, 17, 46, 16},
      {3, -8, -10, 42, 24},
      {-1, 5, -11, 10, 16},
      {0, 0, 1, -2, 4}
    }, 1, 1);
  }
}
