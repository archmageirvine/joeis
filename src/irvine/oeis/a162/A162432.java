package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162432 Row 3 of table A162430.
 * @author Gregory Morse
 */
public class A162432 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162432() {
    super(0, false, Projection.ROW, 3);
  }
}
