package irvine.oeis.a162;

import irvine.oeis.gf.TriangularSeriesWindows;

/**
 * A162425 Row 2 of table A162424.
 * @author Gregory Morse
 */
public class A162425 extends TriangularSeriesWindows {

  /** Construct the sequence. */
  public A162425() {
    super(0, true, Projection.ROW, 2);
  }
}
