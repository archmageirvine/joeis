package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162428 Antidiagonal sums of table A162424.
 * @author Gregory Morse
 */
public class A162428 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162428() {
    super(0, true, Projection.SUM, 0);
  }
}
