package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162433 Row 4 of table A162430.
 * @author Gregory Morse
 */
public class A162433 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162433() {
    super(0, false, Projection.ROW, 4);
  }
}
