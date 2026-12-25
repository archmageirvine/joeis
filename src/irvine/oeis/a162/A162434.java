package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162434 Antidiagonal sums of table A162430.
 * @author Gregory Morse
 */
public class A162434 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162434() {
    super(1, false, Projection.SUM, 0);
  }
}
